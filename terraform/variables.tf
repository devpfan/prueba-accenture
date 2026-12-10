variable "neon_api_key" {
  description = "Clave API de Neon; suministrar mediante TF_VAR_neon_api_key."
  type        = string
  sensitive   = true
}

variable "project_name" {
  description = "Nombre del proyecto en Neon."
  type        = string
  default     = "franchise-api"
}

variable "org_id" {
  type        = string
  description = "ID de la organización en Neon"
}

variable "region_id" {
  type        = string
  default     = "aws-us-east-1"
  description = "Identificador de la región de Neon"
}



variable "postgres_version" {
  description = "Versión principal de PostgreSQL."
  type        = number
  default     = 16
}

variable "branch_name" {
  description = "Nombre de la rama principal del proyecto Neon."
  type        = string
  default     = "main"
}

variable "database_name" {
  description = "Nombre de la base de datos PostgreSQL."
  type        = string
  default     = "franchise_db"
}

variable "database_user" {
  description = "Nombre del rol PostgreSQL por defecto."
  type        = string
  default     = "franchise_user"
}
