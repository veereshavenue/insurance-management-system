import { Component } from '@angular/core';
import {
  FormBuilder,
  FormGroup,
  Validators
} from '@angular/forms';

@Component({
  selector: 'app-contact',
  templateUrl: './contact.component.html',
  styleUrls: ['./contact.component.scss']
})
export class ContactComponent {

  contactForm!: FormGroup;

  constructor(private fb: FormBuilder){}

  ngOnInit(): void {

    this.contactForm = this.fb.group({

      name: ['', Validators.required],

      email: [
        '',
        [
          Validators.required,
          Validators.email
        ]
      ],

      mobile: ['', Validators.required],

      subject: ['', Validators.required],

      message: ['', Validators.required]

    });

  }

  sendMessage(){

    if(this.contactForm.valid){

      console.log(this.contactForm.value);

      alert("Message Sent Successfully");

      this.contactForm.reset();

    }

  }

}