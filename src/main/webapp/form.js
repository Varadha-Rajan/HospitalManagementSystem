function checkPasswordMatch() {
  var password = document.getElementById("password").value;
  var confirmPassword = document.getElementById("cpassword").value;
  var message = document.getElementById("message");
  if (!message) return;
  if (password === confirmPassword) {
    message.style.color = "#5dd05d";
    message.innerHTML = "Matched";
  } else {
    message.style.color = "#f55252";
    message.innerHTML = "Not Matching";
  }
}

function alphaOnly(event) {
  var key = event.keyCode;
  return ((key >= 65 && key <= 90) || (key >= 97 && key <= 122) || key === 8 || key === 32);
}

function checkLength() {
  var pass1 = document.getElementById("password");
  if (!pass1) return true;
  if (pass1.value.length < 6) {
    alert("Password must be at least 6 characters long. Try again!");
    return false;
  }
  return true;
}
