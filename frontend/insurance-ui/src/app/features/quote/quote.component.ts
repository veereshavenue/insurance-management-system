import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';

@Component({
  selector: 'app-quote',
  templateUrl: './quote.component.html',
  styleUrls: ['./quote.component.scss']
})
export class QuoteComponent {
  quoteForm!: FormGroup;

  constructor(private fb: FormBuilder) {}

  ngOnInit(): void {

    this.quoteForm = this.fb.group({

      fullName: [
        '',
        Validators.required
      ],

      email: [
        '',
        [
          Validators.required,
          Validators.email
        ]
      ],

      mobile: [
        '',
        [
          Validators.required,
          Validators.pattern("^[0-9]{10}$")
        ]
      ],

      insuranceType: [
        '',
        Validators.required
      ]

    });

  }

  submitQuote() {

    if (this.quoteForm.valid) {

      console.log(this.quoteForm.value);

      alert("Quote request submitted successfully.");

      this.quoteForm.reset();

    }

  }

}

