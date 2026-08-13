# Git Flow - QA Automation Banco Cuscatlán

## 📋 Descripción

Este proyecto utiliza **Git Flow** como modelo de ramificación. Git Flow es un modelo de desarrollo que facilita la gestión de versiones y permite trabajar en múltiples características simultáneamente sin conflictos.

---

## 🌳 Estructura de Ramas

```
main (producción)
  └── develop (desarrollo)
        ├── feature/ui-contact-us (Caso 1 y 2)
        ├── feature/ui-login-cart (Caso 3 UI)
        └── feature/api-users-testing (Prueba 2 - API)
```

### **Ramas Principales**

| Rama | Propósito | Ambiente |
|------|-----------|----------|
| `main` | Código de producción | Producción |
| `develop` | Integración de features | Staging/Testing |

### **Ramas Secundarias**

| Rama | Propósito | Creada desde | Merge a |
|------|-----------|--------------|---------|
| `feature/*` | Desarrollo de funcionalidades | `develop` | `develop` (Pull Request) |
| `hotfix/*` | Parches urgentes | `main` | `main` + `develop` |
| `release/*` | Preparación de release | `develop` | `main` + `develop` |

---

## 📝 Workflow - Paso a Paso

### **1. Crear una Nueva Feature**

```bash
# Actualizar develop
git checkout develop
git pull origin develop

# Crear rama feature
git checkout -b feature/nombre-descriptivo
```

**Ejemplos:**
```bash
git checkout -b feature/ui-contact-us
git checkout -b feature/api-users-testing
```

### **2. Desarrollar en la Feature**

```bash
# Hacer cambios y commits
git add .
git commit -m "feat: descripción del cambio"
git push origin feature/nombre-descriptivo
```

### **3. Crear Pull Request (PR)**

- Abrir PR en GitHub/GitLab desde `feature/*` → `develop`
- Requerir revisión de código
- Resolver comentarios si hay
- Merge cuando esté aprobado

### **4. Merge a Develop**

```bash
git checkout develop
git pull origin develop
git merge --no-ff feature/nombre-descriptivo
git push origin develop
```

### **5. Crear Release**

```bash
git checkout -b release/1.0.0 develop
# Bump version en pom.xml
git commit -am "chore: release version 1.0.0"
git push origin release/1.0.0
```

### **6. Merge a Main (Producción)**

```bash
# Hacer PR de release/1.0.0 → main
# Después del merge:
git checkout main
git pull origin main
git tag -a v1.0.0 -m "Release version 1.0.0"
git push origin v1.0.0
```

---

## 🔧 Convenciones de Commits

Seguimos **Conventional Commits** para mantener el historial limpio:

```bash
feat:  nueva funcionalidad
fix:   corrección de bug
docs:  cambios en documentación
style: cambios de formato sin lógica
refactor: refactorización de código
test:  agregar o actualizar tests
chore: cambios de configuración
```

### **Ejemplos:**

```bash
git commit -m "feat: agregar validación de login"
git commit -m "fix: corregir cálculo de carrito"
git commit -m "test: agregar pruebas de API usuarios"
git commit -m "docs: actualizar README"
```

---

## 📊 Estado Actual del Proyecto

### **Ramas Activas:**
- ✅ `main` - Versión estable (producción)
- ✅ `develop` - Rama de integración
- ✅ `feature/ui-contact-us` - Casos 1 y 2 (Contact Us)
- ✅ `feature/ui-login-cart` - Caso 3 (Login y Carrito)
- ✅ `feature/api-users-testing` - Prueba 2 (API ReqRes)

### **Status:**
- ✅ Todas las features implementadas
- ✅ Tests pasando
- ✅ Documentación completa
- ✅ Listo para release v1.0.0

---

## 🚀 Cómo Hacer un Release

### **Paso 1: Preparar Release**

```bash
git checkout develop
git pull origin develop
git checkout -b release/1.0.0
```

### **Paso 2: Actualizar versión**

En `pom.xml`:
```xml
<version>1.0.0</version>
```

Commit:
```bash
git commit -am "chore: release version 1.0.0"
git push origin release/1.0.0
```

### **Paso 3: Merge a Main y Tag**

```bash
git checkout main
git pull origin main
git merge --no-ff release/1.0.0
git tag -a v1.0.0 -m "Release QA Automation v1.0.0 - Banco Cuscatlán"
git push origin main
git push origin v1.0.0
```

### **Paso 4: Merge back a Develop**

```bash
git checkout develop
git merge --no-ff release/1.0.0
git push origin develop
git branch -d release/1.0.0
git push origin --delete release/1.0.0
```

---

## ⚠️ Hotfix (Parches Urgentes)

Si hay un bug en producción:

```bash
# Crear hotfix desde main
git checkout -b hotfix/nombre main

# Hacer cambios y commit
git commit -am "fix: descripción del parche"

# Merge a main
git checkout main
git merge --no-ff hotfix/nombre
git tag -a v1.0.1 -m "Hotfix v1.0.1"
git push origin main v1.0.1

# Merge a develop
git checkout develop
git merge --no-ff hotfix/nombre
git push origin develop

# Eliminar rama hotfix
git branch -d hotfix/nombre
git push origin --delete hotfix/nombre
```

---

## 📌 Reglas Importantes

1. **Never merge directly to `main`** - Siempre usar Pull Requests
2. **Siempre hacer Pull Requests** - Código review obligatorio
3. **Mantener develop actualizado** - `git pull origin develop` regularmente
4. **No force push** - A menos que sea absolutamente necesario
5. **Nombrar ramas descriptivamente** - `feature/ui-login-validation` es mejor que `feature/fix`

---

## 🔍 Verificar Status

```bash
# Ver ramas locales
git branch

# Ver todas las ramas (local + remoto)
git branch -a

# Ver historial de commits
git log --oneline --graph --all

# Ver estado actual
git status
```