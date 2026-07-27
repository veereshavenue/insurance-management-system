import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private apiUrl = 'http://localhost:8081/api/customers';

  constructor(private http: HttpClient) { }

  register(customer: any): Observable<any> {
    return this.http.post<any>(this.apiUrl, customer);
  }

  login(loginData: any): Observable<any> {
    return this.http.post(
      `${this.apiUrl}/login`,
      loginData,
      { responseType: 'text' }
    );
  }

}