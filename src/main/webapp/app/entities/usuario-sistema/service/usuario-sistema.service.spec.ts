import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IUsuarioSistema } from '../usuario-sistema.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../usuario-sistema.test-samples';

import { RestUsuarioSistema, UsuarioSistemaService } from './usuario-sistema.service';

const requireRestSample: RestUsuarioSistema = {
  ...sampleWithRequiredData,
  ultimoAcceso: sampleWithRequiredData.ultimoAcceso?.toJSON(),
  fechaCreacion: sampleWithRequiredData.fechaCreacion?.toJSON(),
  fechaActualizacion: sampleWithRequiredData.fechaActualizacion?.toJSON(),
};

describe('UsuarioSistema Service', () => {
  let service: UsuarioSistemaService;
  let httpMock: HttpTestingController;
  let expectedResult: IUsuarioSistema | IUsuarioSistema[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(UsuarioSistemaService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  describe('Service methods', () => {
    it('should find an element', () => {
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.find(123).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should create a UsuarioSistema', () => {
      const usuarioSistema = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(usuarioSistema).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a UsuarioSistema', () => {
      const usuarioSistema = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(usuarioSistema).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a UsuarioSistema', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of UsuarioSistema', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a UsuarioSistema', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addUsuarioSistemaToCollectionIfMissing', () => {
      it('should add a UsuarioSistema to an empty array', () => {
        const usuarioSistema: IUsuarioSistema = sampleWithRequiredData;
        expectedResult = service.addUsuarioSistemaToCollectionIfMissing([], usuarioSistema);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(usuarioSistema);
      });

      it('should not add a UsuarioSistema to an array that contains it', () => {
        const usuarioSistema: IUsuarioSistema = sampleWithRequiredData;
        const usuarioSistemaCollection: IUsuarioSistema[] = [
          {
            ...usuarioSistema,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addUsuarioSistemaToCollectionIfMissing(usuarioSistemaCollection, usuarioSistema);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a UsuarioSistema to an array that doesn't contain it", () => {
        const usuarioSistema: IUsuarioSistema = sampleWithRequiredData;
        const usuarioSistemaCollection: IUsuarioSistema[] = [sampleWithPartialData];
        expectedResult = service.addUsuarioSistemaToCollectionIfMissing(usuarioSistemaCollection, usuarioSistema);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(usuarioSistema);
      });

      it('should add only unique UsuarioSistema to an array', () => {
        const usuarioSistemaArray: IUsuarioSistema[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const usuarioSistemaCollection: IUsuarioSistema[] = [sampleWithRequiredData];
        expectedResult = service.addUsuarioSistemaToCollectionIfMissing(usuarioSistemaCollection, ...usuarioSistemaArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const usuarioSistema: IUsuarioSistema = sampleWithRequiredData;
        const usuarioSistema2: IUsuarioSistema = sampleWithPartialData;
        expectedResult = service.addUsuarioSistemaToCollectionIfMissing([], usuarioSistema, usuarioSistema2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(usuarioSistema);
        expect(expectedResult).toContain(usuarioSistema2);
      });

      it('should accept null and undefined values', () => {
        const usuarioSistema: IUsuarioSistema = sampleWithRequiredData;
        expectedResult = service.addUsuarioSistemaToCollectionIfMissing([], null, usuarioSistema, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(usuarioSistema);
      });

      it('should return initial array if no UsuarioSistema is added', () => {
        const usuarioSistemaCollection: IUsuarioSistema[] = [sampleWithRequiredData];
        expectedResult = service.addUsuarioSistemaToCollectionIfMissing(usuarioSistemaCollection, undefined, null);
        expect(expectedResult).toEqual(usuarioSistemaCollection);
      });
    });

    describe('compareUsuarioSistema', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareUsuarioSistema(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 25846 };
        const entity2 = null;

        const compareResult1 = service.compareUsuarioSistema(entity1, entity2);
        const compareResult2 = service.compareUsuarioSistema(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 25846 };
        const entity2 = { id: 17567 };

        const compareResult1 = service.compareUsuarioSistema(entity1, entity2);
        const compareResult2 = service.compareUsuarioSistema(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 25846 };
        const entity2 = { id: 25846 };

        const compareResult1 = service.compareUsuarioSistema(entity1, entity2);
        const compareResult2 = service.compareUsuarioSistema(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
