# Challenge — Créer une application météo résiliente aux erreurs réseau

Solution du challenge ComposeChef **[« Créer une application météo résiliente aux erreurs réseau »](https://composechef.com/fr/challenges)**.

Alizé est une application météo pour Android. Elle affiche la météo d'une Ville, les prochaines heures et les sept prochains jours, et elle permet de chercher une autre ville. Quand le réseau lâche, elle ne plante pas : elle explique ce qui s'est passé, te laisse réessayer, et garde à l'écran la dernière météo chargée.

C'est une façon de résoudre le challenge, pas la seule. Compare-la avec ta version.

## Lancer l'app

Ouvre le dossier dans Android Studio, attends la fin de la synchronisation Gradle, puis lance l'app sur un émulateur ou un téléphone sous Android 8 ou plus. Il faut une connexion internet : la météo vient de l'API du playground de ComposeChef.

## Voir comment elle réagit aux erreurs

Dans `WeatherApiConfig.kt`, passe `chaos` à `true` : l'API renvoie alors des erreurs et des réponses lentes au hasard. Relance l'app, puis tire l'écran vers le bas plusieurs fois.

Passe `nextSchema` à `true` pour tester la prochaine version de l'API, avec des champs en plus et des conditions météo que l'app ne connaît pas encore.

## Où trouver quoi

- `data` : les appels à l'API et le repository.
- `ui/features/weather` : l'écran de la météo.
- `ui/features/search` : la recherche d'une ville.

Une question, ou tu veux partager ton code ? Passe sur le [Discord ComposeChef](https://composechef.com/discord).
