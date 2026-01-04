<?php
namespace App\Http\Controllers\Auth;

use App\Http\Controllers\Controller;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Auth;
Http::post('http://localhost:8081/kafka/client', [
    'id' => $user->id,
    'nom' => $user->name,
    'email' => $user->email
]);

class LoginController extends Controller
{
   
    public function login(Request $request)  // Cette méthode gère POST
    {
        $credentials = $request->validate([
            'email' => 'required|email',
            'password' => 'required',
        ]);

        if (Auth::attempt($credentials)) {
            $request->session()->regenerate();
            return redirect()->route('home')->with('success', 'Connexion réussie !');
        }

        return back()->withErrors([
            'email' => 'Les identifiants sont incorrects.',
        ]);
    }
}