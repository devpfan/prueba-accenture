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
  name       = "franchise-api"
  org_id     = var.org_id
  region_id  = var.region_id
  pg_version = 16
  history_retention_seconds = 21600

  branch {
    name          = "main"
    database_name = "franchise_db"
    role_name     = "franchise_user"
  }
}

