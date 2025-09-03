import { Component } from '@angular/core';
import { ChatbotService } from './chatbot.service';

interface Message { who: 'user'|'bot'; text: string; when: Date; }

@Component({
  selector: 'app-chatbot',
  templateUrl: './chatbot.component.html',
  styleUrls: ['./chatbot.component.css']
})
export class ChatbotComponent {
  messages: Message[] = [
    { who: 'bot', text: 'Bonjour! Je suis votre assistant voyages d’affaires. Comment puis-je aider ?', when: new Date() }
  ];
  input = '';
  loading = false;

  constructor(private bot: ChatbotService) {}

  send(){
    const text = this.input.trim();
    if(!text) return;
    this.messages.push({ who: 'user', text, when: new Date() });
    this.input = '';
    this.loading = true;
    this.bot.chat(text).subscribe({
      next: (res) => {
        this.messages.push({ who: 'bot', text: res.reply || '—', when: new Date() });
        this.loading = false;
      },
      error: () => { this.messages.push({ who: 'bot', text: "Désolé, je suis indisponible.", when: new Date() }); this.loading = false; }
    });
  }
}
