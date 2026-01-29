export enum Sexo {
  M = 'M',
  F = 'F'
}

export interface Pessoa {
  id: number;
  nome: string;
  dataNascimento: string; // LocalDate format: YYYY-MM-DD
  cpf: string;
  sexo: Sexo;
  altura: number;
  peso: number;
}

export interface PessoaCreate {
  nome: string;
  dataNascimento: string;
  cpf: string;
  sexo: Sexo;
  altura: number;
  peso: number;
}

export interface PessoaFiltro {
  id?: number;
  nome?: string;
  dataNascimento?: string;
  cpf?: string;
  sexo?: Sexo;
  altura?: number;
  peso?: number;
  pagina?: number;
  quantidade?: number;
}

export interface PesoIdeal {
  id: number;
  sexo: Sexo;
  altura: number;
  pesoIdeal: number;
}

export interface Page<T> {
  content: T[];
  totalElements: number;
  totalPages: number;
  size: number;
  number: number;
  first: boolean;
  last: boolean;
  empty: boolean;
}
