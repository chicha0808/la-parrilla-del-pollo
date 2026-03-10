import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { AmbienteDetailComponent } from './ambiente-detail.component';

describe('Ambiente Management Detail Component', () => {
  let comp: AmbienteDetailComponent;
  let fixture: ComponentFixture<AmbienteDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AmbienteDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./ambiente-detail.component').then(m => m.AmbienteDetailComponent),
              resolve: { ambiente: () => of({ id: 15482 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(AmbienteDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(AmbienteDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load ambiente on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', AmbienteDetailComponent);

      // THEN
      expect(instance.ambiente()).toEqual(expect.objectContaining({ id: 15482 }));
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
