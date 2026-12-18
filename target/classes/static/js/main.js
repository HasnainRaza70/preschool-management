// Main Javascript for Rainbow Preschool Saphale

document.addEventListener('DOMContentLoaded', function() {
    
    // Set active link in Navbar based on URL path
    const path = window.location.pathname;
    const navLinks = document.querySelectorAll('.nav-link');
    navLinks.forEach(link => {
        const href = link.getAttribute('href');
        if (path === href || (path.startsWith(href) && href !== '/')) {
            link.classList.add('active');
        } else {
            link.classList.remove('active');
        }
    });

    // Form Client-side Validation (only if form exists on page)
    const admissionForm = document.getElementById('admissionForm');
    if (admissionForm) {
        admissionForm.addEventListener('submit', function(event) {
            let isValid = true;
            
            // Clear previous errors
            document.querySelectorAll('.error-feedback').forEach(el => el.textContent = '');
            document.querySelectorAll('.form-control, .form-select').forEach(el => el.classList.remove('is-invalid'));

            // Student Name
            const studentName = document.getElementById('studentName');
            if (!studentName.value.trim() || studentName.value.trim().length < 2) {
                showError(studentName, 'Student Name must be at least 2 characters.');
                isValid = false;
            }

            // Parent Name
            const parentName = document.getElementById('parentName');
            if (!parentName.value.trim() || parentName.value.trim().length < 2) {
                showError(parentName, 'Parent Name must be at least 2 characters.');
                isValid = false;
            }

            // Mobile Number
            const mobileNumber = document.getElementById('mobileNumber');
            const phonePattern = /^[0-9]{10}$/;
            if (!phonePattern.test(mobileNumber.value.trim())) {
                showError(mobileNumber, 'Mobile number must be a valid 10-digit number.');
                isValid = false;
            }

            // Email
            const email = document.getElementById('email');
            const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
            if (!emailPattern.test(email.value.trim())) {
                showError(email, 'Please enter a valid email address.');
                isValid = false;
            }

            // Date of Birth
            const dob = document.getElementById('dob');
            if (!dob.value) {
                showError(dob, 'Date of Birth is required.');
                isValid = false;
            } else {
                const dobDate = new Date(dob.value);
                const today = new Date();
                if (dobDate >= today) {
                    showError(dob, 'Date of Birth must be in the past.');
                    isValid = false;
                }
            }

            // Gender
            const gender = document.getElementById('gender');
            if (!gender.value) {
                showError(gender, 'Gender is required.');
                isValid = false;
            }

            // Address
            const address = document.getElementById('address');
            if (!address.value.trim() || address.value.trim().length < 10) {
                showError(address, 'Address must be at least 10 characters.');
                isValid = false;
            }

            // Class Selection
            const classSelection = document.getElementById('classSelection');
            if (!classSelection.value) {
                showError(classSelection, 'Please select a class.');
                isValid = false;
            }

            if (!isValid) {
                event.preventDefault(); // Stop form submission
            }
        });
    }

    // Confirmation for deletes in admin panel
    const deleteForms = document.querySelectorAll('.delete-form');
    deleteForms.forEach(form => {
        form.addEventListener('submit', function(event) {
            const studentName = this.getAttribute('data-student-name') || 'this application';
            const confirmed = confirm(`Are you sure you want to delete the admission application of ${studentName}?`);
            if (!confirmed) {
                event.preventDefault();
            }
        });
    });

    // Custom Error Helper
    function showError(inputElement, message) {
        inputElement.classList.add('is-invalid');
        const parent = inputElement.parentElement;
        let feedback = parent.querySelector('.error-feedback');
        if (!feedback) {
            feedback = document.createElement('div');
            feedback.className = 'error-feedback';
            parent.appendChild(feedback);
        }
        feedback.textContent = message;
    }
});
