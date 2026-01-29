import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Pessoa, PessoaCreate, PessoaFiltro, PesoIdeal, Page } from '../models/pessoa.model';

@Injectable({
  providedIn: 'root'
})
export class PessoaService {
  private apiUrl = 'http://localhost:8080/pessoas';

  constructor(private http: HttpClient) { }

  listar(filtro: PessoaFiltro = {}): Observable<Page<Pessoa>> {
    let params = new HttpParams();

    if (filtro.id) params = params.set('id', filtro.id.toString());
    if (filtro.nome) params = params.set('nome', filtro.nome);
    if (filtro.dataNascimento) params = params.set('dataNascimento', filtro.dataNascimento);
    if (filtro.cpf) params = params.set('cpf', filtro.cpf);
    if (filtro.sexo) params = params.set('sexo', filtro.sexo);
    if (filtro.altura) params = params.set('altura', filtro.altura.toString());
    if (filtro.peso) params = params.set('peso', filtro.peso.toString());
    if (filtro.pagina !== undefined) params = params.set('pagina', filtro.pagina.toString());
    if (filtro.quantidade) params = params.set('quantidade', filtro.quantidade.toString());

    return this.http.get<Page<Pessoa>>(this.apiUrl, { params });
  }

  buscarPorId(id: number): Observable<Pessoa> {
    return this.http.get<Pessoa>(`${this.apiUrl}/${id}`);
  }

  criar(pessoa: PessoaCreate): Observable<Pessoa> {
    return this.http.post<Pessoa>(this.apiUrl, pessoa);
  }

  editar(id: number, pessoa: Pessoa): Observable<Pessoa> {
    return this.http.put<Pessoa>(`${this.apiUrl}/${id}`, pessoa);
  }

  deletar(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  calcularPesoIdeal(id: number): Observable<PesoIdeal> {
    return this.http.get<PesoIdeal>(`${this.apiUrl}/${id}/peso-ideal`);
  }
}


