// VERSION DE DEBUG ULTRA-SIMPLE
console.log("DEBUG SCRIPT LOADED");

window.addEventListener("load", function() {
    console.log("Window loaded");
    
    setTimeout(function() {
        const loginView = document.getElementById("loginView");
        const registerView = document.getElementById("registerView");
        const goRegister = document.getElementById("goRegister");
        const goLogin = document.getElementById("goLogin");
        
        console.log("=== ELEMENTS FOUND ===");
        console.log("loginView:", loginView);
        console.log("registerView:", registerView);
        console.log("goRegister:", goRegister);
        console.log("goLogin:", goLogin);
        
        if (goRegister) {
            console.log("Adding click listener to goRegister");
            goRegister.onclick = function(e) {
                e.preventDefault();
                console.log("REGISTER CLICKED!");
                
                if (loginView) {
                    loginView.classList.remove("is-active");
                    loginView.style.display = "none";
                    console.log("Login view hidden");
                }
                
                if (registerView) {
                    registerView.classList.add("is-active");
                    registerView.style.display = "block";
                    console.log("Register view shown");
                }
                
                return false;
            };
        } else {
            console.error("goRegister button NOT FOUND!");
        }
        
        if (goLogin) {
            console.log("Adding click listener to goLogin");
            goLogin.onclick = function(e) {
                e.preventDefault();
                console.log("LOGIN CLICKED!");
                
                if (registerView) {
                    registerView.classList.remove("is-active");
                    registerView.style.display = "none";
                    console.log("Register view hidden");
                }
                
                if (loginView) {
                    loginView.classList.add("is-active");
                    loginView.style.display = "block";
                    console.log("Login view shown");
                }
                
                return false;
            };
        } else {
            console.error("goLogin button NOT FOUND!");
        }
        
        console.log("=== DEBUG SETUP COMPLETE ===");
    }, 500);
});
