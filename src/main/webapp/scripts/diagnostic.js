// COPIEZ ET COLLEZ CE CODE DANS LA CONSOLE DU NAVIGATEUR POUR DIAGNOSTIQUER LE PROBLÈME

console.log("===== DIAGNOSTIC LOGIN/REGISTER SWITCH =====");

// 1. Vérifier que les éléments existent
const loginView = document.getElementById("loginView");
const registerView = document.getElementById("registerView");
const goRegister = document.getElementById("goRegister");
const goLogin = document.getElementById("goLogin");
const modePill = document.getElementById("modePill");

console.log("1. ÉLÉMENTS HTML:");
console.log("   loginView:", loginView ? "✅ TROUVÉ" : "❌ MANQUANT");
console.log("   registerView:", registerView ? "✅ TROUVÉ" : "❌ MANQUANT");
console.log("   goRegister:", goRegister ? "✅ TROUVÉ" : "❌ MANQUANT");
console.log("   goLogin:", goLogin ? "✅ TROUVÉ" : "❌ MANQUANT");
console.log("   modePill:", modePill ? "✅ TROUVÉ" : "❌ MANQUANT");

// 2. Vérifier les classes CSS
if (loginView && registerView) {
    console.log("\n2. CLASSES CSS:");
    console.log("   loginView classes:", loginView.className);
    console.log("   registerView classes:", registerView.className);
    
    // 3. Vérifier le display
    const loginComputed = window.getComputedStyle(loginView);
    const registerComputed = window.getComputedStyle(registerView);
    
    console.log("\n3. COMPUTED DISPLAY:");
    console.log("   loginView display:", loginComputed.display);
    console.log("   registerView display:", registerComputed.display);
    
    console.log("\n4. INLINE STYLES:");
    console.log("   loginView style.display:", loginView.style.display || "non défini");
    console.log("   registerView style.display:", registerView.style.display || "non défini");
}

// 5. Vérifier le script chargé
const scriptTag = document.querySelector('script[src*="login.js"]');
console.log("\n5. SCRIPT CHARGÉ:");
if (scriptTag) {
    console.log("   ✅ Script trouvé:", scriptTag.src);
    const urlParams = new URLSearchParams(scriptTag.src.split('?')[1]);
    console.log("   Version:", urlParams.get('v') || "pas de version");
} else {
    console.log("   ❌ Script login.js NON TROUVÉ");
}

// 6. Test manuel de switch
console.log("\n6. TEST MANUEL:");
console.log("   Tapez dans la console:");
console.log("   switchToRegister()  // pour afficher le formulaire register");
console.log("   switchToLogin()     // pour afficher le formulaire login");

window.switchToRegister = function() {
    if (loginView && registerView) {
        loginView.classList.remove("is-active");
        registerView.classList.remove("is-active");
        loginView.style.display = "none";
        registerView.style.display = "none";
        
        registerView.classList.add("is-active");
        registerView.style.display = "block";
        console.log("✅ Basculé vers REGISTER");
    } else {
        console.error("❌ Éléments manquants!");
    }
};

window.switchToLogin = function() {
    if (loginView && registerView) {
        loginView.classList.remove("is-active");
        registerView.classList.remove("is-active");
        loginView.style.display = "none";
        registerView.style.display = "none";
        
        loginView.classList.add("is-active");
        loginView.style.display = "block";
        console.log("✅ Basculé vers LOGIN");
    } else {
        console.error("❌ Éléments manquants!");
    }
};

// 7. Vérifier les event listeners
console.log("\n7. EVENT LISTENERS:");
if (goRegister) {
    const listeners = getEventListeners ? getEventListeners(goRegister) : "N/A (Chrome uniquement)";
    console.log("   goRegister listeners:", listeners);
}

console.log("\n===== FIN DU DIAGNOSTIC =====");
console.log("Si tout est ✅, le problème vient du cache.");
console.log("Faites: Ctrl+Shift+Delete, videz le cache, puis Ctrl+F5");
