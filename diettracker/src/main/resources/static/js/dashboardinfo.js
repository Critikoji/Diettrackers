        document.addEventListener("DOMContentLoaded", function() {
          const userData = JSON.parse(localStorage.getItem('user')); //This is important as it will get the data from the stored in our database without any expiration
          if(userData) {
            document.getElementById('userName').textContent = userData.firstName + " " + userData.surname;
            let dob = new Date(userData.dateOfBirth);
            let age = new Date().getFullYear() - dob.getFullYear();
            document.getElementById('age').textContent = 'Age: ' + age;
            document.getElementById('gender').textContent = 'Gender: ' + userData.gender;
            document.getElementById('weight').textContent = 'Weight: ' + userData.weight + ' kg';
            let heightCm = userData.height;
            document.getElementById('height').textContent = 'Height: ' + heightCm.toFixed(2) + ' cm';
          }
        });