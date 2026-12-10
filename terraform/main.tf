terraform {
  required_version = ">= 1.5.0"

  required_providers {
    neon = {
      source  = "kislerdm/neon"
      version = "~> 0.18.0"
    }
  }
}

provider "neon" {
  api_key = var.neon_api_key
}

resource "neon_project" "franchise" {
  name       = var.project_name
  region_id  = var.region_id
  pg_version = var.postgres_version

  branch {
    name          = var.branch_name
    database_name = var.database_name
    role_name     = var.database_user
  }
}
