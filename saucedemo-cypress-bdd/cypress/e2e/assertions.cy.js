describe('SauceDemo UI assertions and aliases', () => {
  beforeEach(() => {
    cy.visit('/');
    cy.login('standard_user', 'secret_sauce');
  });

  it('asserts that the inventory list is visible', () => {
    cy.get('.inventory_list').should('be.visible');
  });

  it('asserts the visible title text', () => {
    cy.get('.title').should('have.text', 'Products');
  });

  it('asserts the product image alt attribute', () => {
    cy.get('.inventory_item_img img')
      .first()
      .should('have.attr', 'alt', 'Sauce Labs Backpack');
  });

  it('navigates to the cart when the cart link is clicked', () => {
    cy.get('.shopping_cart_link').should('be.visible').click();
    cy.url().should('include', '/cart.html');
  });

  it('does not show a login error after a successful login', () => {
    cy.get('[data-test="error"]').should('not.exist');
  });

  it('stores and reuses an alias for the cart link', () => {
    cy.get('.shopping_cart_link').as('cartLink');
    cy.get('@cartLink').should('be.visible');
    cy.get('@cartLink').click();
    cy.url().should('include', '/cart.html');
    cy.get('@cartLink').should('be.visible');
  });
});
