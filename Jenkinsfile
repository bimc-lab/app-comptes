// Pipeline standard BIMC : build, tests, sécurité, publication et déploiement sont dans la shared library.
// L'application DÉCLARE ses besoins, la bibliothèque les VALIDE (paramètres inconnus refusés).
@Library('bimc-pipeline@main') _

javaServicePipeline(
    app:        'app-comptes',
    skipTests:  true,          // nom de l'application (obligatoire)
    port:       8080,                   // port d'écoute en INT, recette et prod (utilisé par le déploiement AWX)
    healthPath: '/actuator/health'      // URL de santé vérifiée après chaque déploiement
)
