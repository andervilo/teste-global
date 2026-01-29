import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { PessoaService } from '../../services/pessoa.service';
import { Pessoa, PesoIdeal } from '../../models/pessoa.model';

@Component({
  selector: 'app-pessoa-detail',
  imports: [CommonModule, RouterModule],
  templateUrl: './pessoa-detail.component.html',
  styleUrl: './pessoa-detail.component.css'
})
export class PessoaDetailComponent implements OnInit {
  pessoa: Pessoa | null = null;
  pesoIdeal: PesoIdeal | null = null;
  loading = false;
  error: string | null = null;

  constructor(
    private pessoaService: PessoaService,
    private route: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (id) {
      this.carregarPessoa(+id);
    }
  }

  carregarPessoa(id: number): void {
    this.loading = true;
    this.pessoaService.buscarPorId(id).subscribe({
      next: (pessoa) => {
        this.pessoa = pessoa;
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Erro ao carregar pessoa';
        console.error(err);
        this.loading = false;
      }
    });
  }

  calcularPesoIdeal(): void {
    if (!this.pessoa) return;

    this.pessoaService.calcularPesoIdeal(this.pessoa.id).subscribe({
      next: (resultado) => {
        this.pesoIdeal = resultado;
      },
      error: (err) => {
        alert('Erro ao calcular peso ideal');
        console.error(err);
      }
    });
  }

  deletar(): void {
    if (!this.pessoa) return;

    if (confirm('Tem certeza que deseja deletar esta pessoa?')) {
      this.pessoaService.deletar(this.pessoa.id).subscribe({
        next: () => {
          this.router.navigate(['/pessoas']);
        },
        error: (err) => {
          alert('Erro ao deletar pessoa');
          console.error(err);
        }
      });
    }
  }

  voltar(): void {
    this.router.navigate(['/pessoas']);
  }
}

