<?php
namespace App\Http\Controllers;

use Illuminate\Http\Request;

class DashboardController extends Controller
{
    public function __construct()
    {
        $this->middleware('auth');
    }

    // Afficher le tableau de bord
    public function index()
    {
        return view('dashboard');
    }
}