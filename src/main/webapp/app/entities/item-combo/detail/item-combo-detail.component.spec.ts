import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { ItemComboDetailComponent } from './item-combo-detail.component';

describe('ItemCombo Management Detail Component', () => {
  let comp: ItemComboDetailComponent;
  let fixture: ComponentFixture<ItemComboDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ItemComboDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./item-combo-detail.component').then(m => m.ItemComboDetailComponent),
              resolve: { itemCombo: () => of({ id: 24071 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(ItemComboDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(ItemComboDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load itemCombo on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', ItemComboDetailComponent);

      // THEN
      expect(instance.itemCombo()).toEqual(expect.objectContaining({ id: 24071 }));
    });
  });

  describe('PreviousState', () => {
    it('should navigate to previous state', () => {
      jest.spyOn(window.history, 'back');
      comp.previousState();
      expect(window.history.back).toHaveBeenCalled();
    });
  });
});
