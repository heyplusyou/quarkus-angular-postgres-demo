import { CommonModule, DatePipe } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';

interface TaskItem {
  id: number;
  title: string;
  done: boolean;
  createdAt: string;
}

@Component({
  selector: 'app-root',
  imports: [CommonModule, FormsModule, DatePipe],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  private readonly http = inject(HttpClient);
  private readonly apiBaseUrl = 'http://localhost:8080/api/tasks';

  tasks: TaskItem[] = [];
  newTitle = '';
  loading = false;
  saving = false;
  error = '';

  constructor() {
    this.loadTasks();
  }

  loadTasks(): void {
    this.loading = true;
    this.error = '';

    this.http.get<TaskItem[]>(this.apiBaseUrl).subscribe({
      next: (tasks) => {
        this.tasks = tasks;
        this.loading = false;
      },
      error: () => {
        this.error = 'Failed to load tasks from the Quarkus API.';
        this.loading = false;
      },
    });
  }

  createTask(): void {
    const title = this.newTitle.trim();
    if (!title) {
      return;
    }

    this.saving = true;
    this.error = '';

    this.http.post<TaskItem>(this.apiBaseUrl, { title }).subscribe({
      next: (task) => {
        this.tasks = [...this.tasks, task];
        this.newTitle = '';
        this.saving = false;
      },
      error: () => {
        this.error = 'Failed to create a task.';
        this.saving = false;
      },
    });
  }
}
