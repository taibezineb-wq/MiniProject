<!-- resources/views/welcome.blade.php -->
<!DOCTYPE html>
<html>
<head>
    <title>Accueil</title>
</head>
<body>
    <h1>Bienvenue</h1>
    
    @if(session('success'))
        <p style="color: green">{{ session('success') }}</p>
    @endif
    
    @auth
        <p>Vous êtes connecté en tant que {{ Auth::user()->name }}</p>
        <a href="{{ route('dashboard') }}">Tableau de bord</a>
        <form method="POST" action="{{ route('logout') }}" style="display: inline;">
            @csrf
            <button type="submit">Déconnexion</button>
        </form>
    @else
        <a href="{{ route('login') }}">Se connecter</a>
        <a href="{{ route('register') }}">S'inscrire</a>
    @endauth
</body>
</html>