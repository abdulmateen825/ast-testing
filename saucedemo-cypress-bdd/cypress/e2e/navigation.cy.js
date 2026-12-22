describe('SauceDemo navigation and checkout', () => {
  it('uses the menu to return from a product to the inventory', () => {
    cy.visit('/');
    cy.get('#user-name').type('standard_user');
    cy.get('#password').type('secret_sauce');
    cy.get('#login-button').click();
    cy.get('.inventory_item_name').first().click();
    cy.get('.inventory_details_name').should('be.visible');

    cy.get('#react-burger-menu-btn').click();
    cy.get('#inventory_sidebar_link').should('be.visible').click();
    cy.url().should('include', '/inventory.html');
    cy.get('.title').should('be.visible').and('have.text', 'Products');
  });

  it('shows the inventory and then a selected product detail page', () => {
    cy.visit('/');
    cy.get('#user-name').type('standard_user');
    cy.get('#password').type('secret_sauce');
    cy.get('#login-button').click();
    cy.url().should('include', '/inventory.html');
    cy.get('.title').should('be.visible').and('have.text', 'Products');

    cy.get('.inventory_item_name').contains('Sauce Labs Backpack').click();
    cy.url().should('include', '/inventory-item.html');
    cy.get('.inventory_details_name')
      .should('be.visible')
      .and('have.text', 'Sauce Labs Backpack');
  });

  it('completes checkout and shows the order confirmation', () => {
    cy.visit('/');
    cy.get('#user-name').type('standard_user');
    cy.get('#password').type('secret_sauce');
    cy.get('#login-button').click();
    cy.get('[data-test="add-to-cart-sauce-labs-backpack"]').click();
    cy.get('.shopping_cart_link').click();
    cy.get('[data-test="checkout"]').click();
    cy.get('[data-test="firstName"]').type('Casey');
    cy.get('[data-test="lastName"]').type('Tester');
    cy.get('[data-test="postalCode"]').type('10001');
    cy.get('[data-test="continue"]').click();
    cy.get('[data-test="finish"]').click();

    cy.url().should('include', '/checkout-complete.html');
    cy.get('.complete-header')
      .should('be.visible')
      .and('have.text', 'Thank you for your order!');
  });
});
