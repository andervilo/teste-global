import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router';
import { PessoaService } from '../../services/pessoa.service';
import { Pessoa, PessoaFiltro, Sexo, Page } from '../../models/pessoa.model';

@Component({
  selector: 'app-pessoa-list',
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './pessoa-list.component.html',
  styleUrl: './pessoa-list.component.css'
})
export class PessoaListComponent implements OnInit {
  pessoas: Pessoa[] = [];
  page: Page<Pessoa> | null = null;
  filtro: PessoaFiltro = {
    pagina: 0,
    quantidade: 20
  };
  sexoEnum = Sexo;
  loading = false;
  error: string | null = null;

  constructor(private pessoaService: PessoaService) {}

  ngOnInit(): void {
    this.buscar();
  }

  buscar(): void {
    this.loading = true;
    this.error = null;
    this.pessoaService.listar(this.filtro).subscribe({
      next: (page) => {
        this.page = page;
        this.pessoas = page.content;
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Erro ao carregar pessoas';
        console.error(err);
        this.loading = false;
      }
    });
  }

  limparFiltros(): void {
    this.filtro = {
      pagina: 0,
      quantidade: 20
    };
    this.buscar();
  }

  proximaPagina(): void {
    if (this.page && !this.page.last) {
      this.filtro.pagina = (this.filtro.pagina || 0) + 1;
      this.buscar();
    }
  }

  paginaAnterior(): void {
    if (this.page && !this.page.first && this.filtro.pagina! > 0) {
      this.filtro.pagina = this.filtro.pagina! - 1;
      this.buscar();
    }
  }

  deletar(id: number): void {
    if (confirm('Tem certeza que deseja deletar esta pessoa?')) {
      this.pessoaService.deletar(id).subscribe({
        next: () => {
          this.buscar();
        },
        error: (err) => {
          alert('Erro ao deletar pessoa');
          console.error(err);
        }
      });
    }
  }
}

