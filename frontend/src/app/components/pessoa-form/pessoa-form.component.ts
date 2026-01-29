import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { PessoaService } from '../../services/pessoa.service';
import { Sexo } from '../../models/pessoa.model';

@Component({
  selector: 'app-pessoa-form',
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './pessoa-form.component.html',
  styleUrl: './pessoa-form.component.css'
})
export class PessoaFormComponent implements OnInit {
  pessoaForm: FormGroup;
  isEditMode = false;
  pessoaId?: number;
  sexoEnum = Sexo;
  loading = false;
  error: string | null = null;

  constructor(
    private fb: FormBuilder,
    private pessoaService: PessoaService,
    private router: Router,
    private route: ActivatedRoute
  ) {
    this.pessoaForm = this.fb.group({
      nome: ['', [Validators.required, Validators.maxLength(150)]],
      dataNascimento: ['', Validators.required],
      cpf: ['', [Validators.required, Validators.maxLength(14)]],
      sexo: ['', Validators.required],
      altura: ['', [Validators.required, Validators.min(0.01), Validators.max(3)]],
      peso: ['', [Validators.required, Validators.min(0.1), Validators.max(500)]]
    });
  }

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (id) {
      this.isEditMode = true;
      this.pessoaId = +id;
      this.carregarPessoa(this.pessoaId);
    }
  }

  carregarPessoa(id: number): void {
    this.loading = true;
    this.pessoaService.buscarPorId(id).subscribe({
      next: (pessoa) => {
        this.pessoaForm.patchValue({
          nome: pessoa.nome,
          dataNascimento: pessoa.dataNascimento,
          cpf: pessoa.cpf,
          sexo: pessoa.sexo,
          altura: pessoa.altura,
          peso: pessoa.peso
        });
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Erro ao carregar pessoa';
        console.error(err);
        this.loading = false;
      }
    });
  }

  salvar(): void {
    if (this.pessoaForm.invalid) {
      this.pessoaForm.markAllAsTouched();
      return;
    }

    this.loading = true;
    this.error = null;

    const formValue = this.pessoaForm.value;

    if (this.isEditMode && this.pessoaId) {
      const pessoaDto = {
        id: this.pessoaId,
        ...formValue
      };
      this.pessoaService.editar(this.pessoaId, pessoaDto).subscribe({
        next: () => {
          this.router.navigate(['/pessoas']);
        },
        error: (err) => {
          this.error = 'Erro ao atualizar pessoa';
          console.error(err);
          this.loading = false;
        }
      });
    } else {
      this.pessoaService.criar(formValue).subscribe({
        next: () => {
          this.router.navigate(['/pessoas']);
        },
        error: (err) => {
          this.error = 'Erro ao criar pessoa';
          console.error(err);
          this.loading = false;
        }
      });
    }
  }

  cancelar(): void {
    this.router.navigate(['/pessoas']);
  }
}


