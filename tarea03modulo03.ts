import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class LibroService {

  private api = 'http://localhost:7070/libros';

  constructor(private http: HttpClient) {}

  getLibros() {
    return this.http.get(this.api);
  }

  guardarLibro(libro: any) {
    return this.http.post(this.api, libro);
  }
}
