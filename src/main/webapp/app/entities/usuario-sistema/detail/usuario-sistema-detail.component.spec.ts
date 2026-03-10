import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { UsuarioSistemaDetailComponent } from './usuario-sistema-detail.component';

describe('UsuarioSistema Management Detail Component', () => {
  let comp: UsuarioSistemaDetailComponent;
  let fixture: ComponentFixture<UsuarioSistemaDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [UsuarioSistemaDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./usuario-sistema-detail.component').then(m => m.UsuarioSistemaDetailComponent),
              resolve: { usuarioSistema: () => of({ id: 25846 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(UsuarioSistemaDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(UsuarioSistemaDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load usuarioSistema on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', UsuarioSistemaDetailComponent);

      // THEN
      expect(instance.usuarioSistema()).toEqual(expect.objectContaining({ id: 25846 }));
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
