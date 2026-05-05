import { MessageRecord } from '../models/message.model';

const API_BASE = 'http://localhost:8080/api';

export class ApiService {
  async getDashboardSummary() {
    const response = await fetch(`${API_BASE}/dashboard/summary`);
    return response.json();
  }

  async getMessages(): Promise<MessageRecord[]> {
    const response = await fetch(`${API_BASE}/messages`);
    return response.json();
  }

  async getFlaggedMessages(): Promise<MessageRecord[]> {
    const response = await fetch(`${API_BASE}/messages/flagged`);
    return response.json();
  }

  async createMessage(payload: Record<string, unknown>) {
    const response = await fetch(`${API_BASE}/messages`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(payload)
    });
    return response.json();
  }

  async reviewMessage(id: string, payload: Record<string, unknown>) {
    const response = await fetch(`${API_BASE}/messages/${id}/review`, {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(payload)
    });
    return response.json();
  }
}
