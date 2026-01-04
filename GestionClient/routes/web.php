<?php

use Illuminate\Support\Facades\Route;
use App\Http\Controllers\Auth\LoginController;
use App\Http\Controllers\Auth\LogoutController;
use App\Http\Controllers\RegisterController;

// Routes pour utilisateurs non authentifiés
Route::middleware('guest')->group(function () {
    // Page d'accueil avec formulaire de login (GET)
    Route::get('/', function () {
        return view('auth.login');
    })->name('login.form');

    // Traitement du login (POST)
    Route::post('/login', [LoginController::class, 'login'])->name('login');

    // Page d'inscription (GET)
    Route::get('/register', function () {
        return view('auth.register');
    })->name('register.form');

    // Traitement de l'inscription (POST)
    Route::post('/register', [RegisterController::class, 'store'])->name('register');
});

// Routes pour utilisateurs authentifiés
Route::middleware('auth')->group(function () {
    // Page home (GET, protégée)
    Route::get('/home', function () {
        return view('home');
    })->name('home');

    // Déconnexion (POST)
    Route::post('/logout', [LogoutController::class, 'logout'])->name('logout');
});