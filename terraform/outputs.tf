output "project_id" {
  description = "Identificador del proyecto Neon."
  value       = neon_project.franchise.id
}

output "branch_id" {
  description = "Identificador de la rama principal."
  value       = neon_project.franchise.default_branch_id
}

output "database_host" {
  description = "Host de conexión de PostgreSQL."
  value       = neon_project.franchise.database_host
}

output "database_name" {
  description = "Nombre de la base de datos PostgreSQL."
  value       = neon_project.franchise.database_name
}

output "database_user" {
  description = "Rol PostgreSQL por defecto."
  value       = neon_project.franchise.database_user
}
