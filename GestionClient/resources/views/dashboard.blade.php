<!-- resources/views/dashboard.blade.php -->
<!DOCTYPE html>
<html>
<head>
    <title>Tableau de bord</title>
</head>
<body>
    <h1>Tableau de bord</h1>
    
    @if(session('success'))
        <p style="color: green">{{ session('success') }}</p>
    @endif
    
    <p>Bienvenue, {{ Auth::user()->name }} !</p>
    <p>Email : {{ Auth::user()->email }}</p>
    <p>Date d'inscription : {{ Auth::user()->created_at->format('d/m/Y') }}</p>
    
    <form method="POST" action="{{ route('logout') }}">
        @csrf
        <button type="submit">Déconnexion</button>
    </form>
</body>
</html>