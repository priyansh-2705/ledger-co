document.addEventListener('DOMContentLoaded', () => {

    const toast = document.getElementById('toast');

    function showToast(message, type = 'success') {
        toast.textContent = message;
        toast.className = `toast ${type}`;

        setTimeout(() => {
            toast.classList.add('hidden');
        }, 3000);
    }

    // Create Loan
    document.getElementById('createLoanForm').addEventListener('submit', async (e) => {
        e.preventDefault();

        const payload = {
            bank: document.getElementById('cl_bank').value,
            borrower: document.getElementById('cl_borrower').value,
            principal: parseInt(document.getElementById('cl_principal').value, 10),
            years: parseInt(document.getElementById('cl_years').value, 10),
            rate: parseInt(document.getElementById('cl_rate').value, 10)
        };

        try {
            const response = await fetch('/api/loans/create', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(payload)
            });

            const text = await response.text();
            if (response.ok) {
                showToast(text, 'success');
                e.target.reset();
            } else {
                showToast(text, 'error');
            }
        } catch (error) {
            showToast('Failed to connect to server.', 'error');
        }
    });

    // Make Payment
    document.getElementById('makePaymentForm').addEventListener('submit', async (e) => {
        e.preventDefault();

        const payload = {
            bank: document.getElementById('mp_bank').value,
            borrower: document.getElementById('mp_borrower').value,
            amount: parseInt(document.getElementById('mp_amount').value, 10),
            emiNo: parseInt(document.getElementById('mp_emino').value, 10)
        };

        try {
            const response = await fetch('/api/loans/payment', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(payload)
            });

            const text = await response.text();
            if (response.ok) {
                showToast(text, 'success');
                e.target.reset();
            } else {
                showToast(text, 'error');
            }
        } catch (error) {
            showToast('Failed to connect to server.', 'error');
        }
    });

    // Get Balance
    document.getElementById('getBalanceForm').addEventListener('submit', async (e) => {
        e.preventDefault();

        const bank = document.getElementById('gb_bank').value;
        const borrower = document.getElementById('gb_borrower').value;
        const emiNo = parseInt(document.getElementById('gb_emino').value, 10);
        const resultBox = document.getElementById('balanceResult');

        try {
            const response = await fetch(`/api/loans/balance?bank=${encodeURIComponent(bank)}&borrower=${encodeURIComponent(borrower)}&emiNo=${emiNo}`);
            const text = await response.text();

            resultBox.classList.remove('hidden');

            if (response.ok) {
                resultBox.textContent = text;
                resultBox.style.color = 'var(--success)';
                resultBox.style.borderColor = 'rgba(16, 185, 129, 0.3)';
                resultBox.style.backgroundColor = 'rgba(16, 185, 129, 0.1)';
            } else {
                resultBox.textContent = text;
                resultBox.style.color = 'var(--error)';
                resultBox.style.borderColor = 'rgba(239, 68, 68, 0.3)';
                resultBox.style.backgroundColor = 'rgba(239, 68, 68, 0.1)';
            }
        } catch (error) {
            showToast('Failed to connect to server.', 'error');
        }
    });
});
