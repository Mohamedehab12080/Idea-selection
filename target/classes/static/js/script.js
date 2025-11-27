// Custom JavaScript for dynamic behavior
document.addEventListener('DOMContentLoaded', function() {
    // Initialize tooltips
    const tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
    const tooltipList = tooltipTriggerList.map(function (tooltipTriggerEl) {
        return new bootstrap.Tooltip(tooltipTriggerEl);
    });

    // Auto-hide alerts after 5 seconds
    const alerts = document.querySelectorAll('.alert');
    alerts.forEach(alert => {
        setTimeout(() => {
            const bsAlert = new bootstrap.Alert(alert);
            bsAlert.close();
        }, 5000);
    });

    // Dynamic team members update with better UX
    const memberSelect = document.getElementById('numberOfMembers');
    if (memberSelect) {
        memberSelect.addEventListener('change', function() {
            updateTeamMembers(this.value);
        });
    }

    // Form validation enhancements
    const forms = document.querySelectorAll('.needs-validation');
    forms.forEach(form => {
        form.addEventListener('submit', function(event) {
            if (!form.checkValidity()) {
                event.preventDefault();
                event.stopPropagation();
            }
            form.classList.add('was-validated');
        }, false);
    });
});

function updateTeamMembers(numberOfMembers) {
    const form = document.querySelector('form');
    const formData = new FormData(form);

    // Get existing member data
    const existingMembers = [];
    for (let i = 0; i < 5; i++) {
        const name = document.querySelector(`[name="teamMembers[${i}].name"]`)?.value || '';
        const studentId = document.querySelector(`[name="teamMembers[${i}].studentId"]`)?.value || '';
        if (name || studentId) {
            existingMembers.push({ name, studentId });
        }
    }

    // Show loading state
    const membersSection = document.getElementById('teamMembersSection');
    membersSection.innerHTML = '<div class="text-center"><div class="spinner"></div><p>Updating form...</p></div>';

    // Send AJAX request
    fetch('/update-members', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded',
        },
        body: new URLSearchParams({
            'numberOfMembers': numberOfMembers,
            'teamName': document.getElementById('teamName')?.value || '',
            ...getMemberDataForAjax(existingMembers, numberOfMembers)
        })
    })
        .then(response => response.text())
        .then(html => {
            membersSection.innerHTML = html;
            // Re-initialize any dynamic behaviors
            initializeMemberForms();
        })
        .catch(error => {
            console.error('Error updating team members:', error);
            membersSection.innerHTML = '<div class="alert alert-danger">Error updating form. Please refresh the page.</div>';
        });
}

function getMemberDataForAjax(existingMembers, numberOfMembers) {
    const data = {};
    for (let i = 0; i < Math.min(existingMembers.length, numberOfMembers); i++) {
        data[`teamMembers[${i}].name`] = existingMembers[i].name;
        data[`teamMembers[${i}].studentId`] = existingMembers[i].studentId;
    }
    return data;
}

function initializeMemberForms() {
    // Add any dynamic behavior for newly created member forms
    const memberForms = document.querySelectorAll('.member-form');
    memberForms.forEach((form, index) => {
        // Add real-time validation
        const inputs = form.querySelectorAll('input');
        inputs.forEach(input => {
            input.addEventListener('input', function() {
                validateMemberInput(this);
            });
        });
    });
}

function validateMemberInput(input) {
    if (input.value.trim() === '') {
        input.classList.add('is-invalid');
        input.classList.remove('is-valid');
    } else {
        input.classList.remove('is-invalid');
        input.classList.add('is-valid');
    }
}

// Team name availability check
function checkTeamNameAvailability() {
    const teamNameInput = document.getElementById('teamName');
    const feedbackElement = document.getElementById('teamNameFeedback');

    if (!teamNameInput || !feedbackElement) return;

    const teamName = teamNameInput.value.trim();

    if (teamName.length < 2) {
        return;
    }

    // Simulate availability check - in real app, you'd make an API call
    setTimeout(() => {
        // This is a mock - replace with actual API call
        const isAvailable = Math.random() > 0.5; // Mock result
        if (isAvailable) {
            feedbackElement.textContent = 'Team name is available!';
            feedbackElement.className = 'valid-feedback d-block';
            teamNameInput.classList.add('is-valid');
            teamNameInput.classList.remove('is-invalid');
        } else {
            feedbackElement.textContent = 'Team name is already taken';
            feedbackElement.className = 'invalid-feedback d-block';
            teamNameInput.classList.add('is-invalid');
            teamNameInput.classList.remove('is-valid');
        }
    }, 500);
}