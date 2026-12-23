import { Component, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-landing-page',
  standalone: true,
  imports: [],
  templateUrl: './landing-page.html',
  styleUrl: './landing-page.css'
})
export class LandingPage {

  private http = inject(HttpClient);

  emitEvent(eventName: string) {

    this.http.post('http://localhost:8080/producer/event', {
      event: eventName
    }).subscribe({

      next: () => {
        console.log('Event Sent');
      },

      error: (err) => {
        console.error('Error emitting event', err);
      }

    });

  }

  handleBuyCourseClick() {
    this.emitEvent('userClick');
  }

}