import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IInsumo } from '../insumo.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../insumo.test-samples';

import { InsumoService, RestInsumo } from './insumo.service';

const requireRestSample: RestInsumo = {
  ...sampleWithRequiredData,
  fechaCreacion: sampleWithRequiredData.fechaCreacion?.toJSON(),
  fechaActualizacion: sampleWithRequiredData.fechaActualizacion?.toJSON(),
};

describe('Insumo Service', () => {
  let service: InsumoService;
  let httpMock: HttpTestingController;
  let expectedResult: IInsumo | IInsumo[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(InsumoService);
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

    it('should create a Insumo', () => {
      const insumo = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(insumo).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a Insumo', () => {
      const insumo = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(insumo).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a Insumo', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of Insumo', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a Insumo', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addInsumoToCollectionIfMissing', () => {
      it('should add a Insumo to an empty array', () => {
        const insumo: IInsumo = sampleWithRequiredData;
        expectedResult = service.addInsumoToCollectionIfMissing([], insumo);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(insumo);
      });

      it('should not add a Insumo to an array that contains it', () => {
        const insumo: IInsumo = sampleWithRequiredData;
        const insumoCollection: IInsumo[] = [
          {
            ...insumo,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addInsumoToCollectionIfMissing(insumoCollection, insumo);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a Insumo to an array that doesn't contain it", () => {
        const insumo: IInsumo = sampleWithRequiredData;
        const insumoCollection: IInsumo[] = [sampleWithPartialData];
        expectedResult = service.addInsumoToCollectionIfMissing(insumoCollection, insumo);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(insumo);
      });

      it('should add only unique Insumo to an array', () => {
        const insumoArray: IInsumo[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const insumoCollection: IInsumo[] = [sampleWithRequiredData];
        expectedResult = service.addInsumoToCollectionIfMissing(insumoCollection, ...insumoArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const insumo: IInsumo = sampleWithRequiredData;
        const insumo2: IInsumo = sampleWithPartialData;
        expectedResult = service.addInsumoToCollectionIfMissing([], insumo, insumo2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(insumo);
        expect(expectedResult).toContain(insumo2);
      });

      it('should accept null and undefined values', () => {
        const insumo: IInsumo = sampleWithRequiredData;
        expectedResult = service.addInsumoToCollectionIfMissing([], null, insumo, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(insumo);
      });

      it('should return initial array if no Insumo is added', () => {
        const insumoCollection: IInsumo[] = [sampleWithRequiredData];
        expectedResult = service.addInsumoToCollectionIfMissing(insumoCollection, undefined, null);
        expect(expectedResult).toEqual(insumoCollection);
      });
    });

    describe('compareInsumo', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareInsumo(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 12940 };
        const entity2 = null;

        const compareResult1 = service.compareInsumo(entity1, entity2);
        const compareResult2 = service.compareInsumo(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 12940 };
        const entity2 = { id: 13583 };

        const compareResult1 = service.compareInsumo(entity1, entity2);
        const compareResult2 = service.compareInsumo(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 12940 };
        const entity2 = { id: 12940 };

        const compareResult1 = service.compareInsumo(entity1, entity2);
        const compareResult2 = service.compareInsumo(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
