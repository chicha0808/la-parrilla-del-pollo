import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IVarianteProducto } from '../variante-producto.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../variante-producto.test-samples';

import { VarianteProductoService } from './variante-producto.service';

const requireRestSample: IVarianteProducto = {
  ...sampleWithRequiredData,
};

describe('VarianteProducto Service', () => {
  let service: VarianteProductoService;
  let httpMock: HttpTestingController;
  let expectedResult: IVarianteProducto | IVarianteProducto[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(VarianteProductoService);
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

    it('should create a VarianteProducto', () => {
      const varianteProducto = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(varianteProducto).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a VarianteProducto', () => {
      const varianteProducto = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(varianteProducto).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a VarianteProducto', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of VarianteProducto', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a VarianteProducto', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addVarianteProductoToCollectionIfMissing', () => {
      it('should add a VarianteProducto to an empty array', () => {
        const varianteProducto: IVarianteProducto = sampleWithRequiredData;
        expectedResult = service.addVarianteProductoToCollectionIfMissing([], varianteProducto);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(varianteProducto);
      });

      it('should not add a VarianteProducto to an array that contains it', () => {
        const varianteProducto: IVarianteProducto = sampleWithRequiredData;
        const varianteProductoCollection: IVarianteProducto[] = [
          {
            ...varianteProducto,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addVarianteProductoToCollectionIfMissing(varianteProductoCollection, varianteProducto);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a VarianteProducto to an array that doesn't contain it", () => {
        const varianteProducto: IVarianteProducto = sampleWithRequiredData;
        const varianteProductoCollection: IVarianteProducto[] = [sampleWithPartialData];
        expectedResult = service.addVarianteProductoToCollectionIfMissing(varianteProductoCollection, varianteProducto);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(varianteProducto);
      });

      it('should add only unique VarianteProducto to an array', () => {
        const varianteProductoArray: IVarianteProducto[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const varianteProductoCollection: IVarianteProducto[] = [sampleWithRequiredData];
        expectedResult = service.addVarianteProductoToCollectionIfMissing(varianteProductoCollection, ...varianteProductoArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const varianteProducto: IVarianteProducto = sampleWithRequiredData;
        const varianteProducto2: IVarianteProducto = sampleWithPartialData;
        expectedResult = service.addVarianteProductoToCollectionIfMissing([], varianteProducto, varianteProducto2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(varianteProducto);
        expect(expectedResult).toContain(varianteProducto2);
      });

      it('should accept null and undefined values', () => {
        const varianteProducto: IVarianteProducto = sampleWithRequiredData;
        expectedResult = service.addVarianteProductoToCollectionIfMissing([], null, varianteProducto, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(varianteProducto);
      });

      it('should return initial array if no VarianteProducto is added', () => {
        const varianteProductoCollection: IVarianteProducto[] = [sampleWithRequiredData];
        expectedResult = service.addVarianteProductoToCollectionIfMissing(varianteProductoCollection, undefined, null);
        expect(expectedResult).toEqual(varianteProductoCollection);
      });
    });

    describe('compareVarianteProducto', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareVarianteProducto(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 15548 };
        const entity2 = null;

        const compareResult1 = service.compareVarianteProducto(entity1, entity2);
        const compareResult2 = service.compareVarianteProducto(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 15548 };
        const entity2 = { id: 17617 };

        const compareResult1 = service.compareVarianteProducto(entity1, entity2);
        const compareResult2 = service.compareVarianteProducto(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 15548 };
        const entity2 = { id: 15548 };

        const compareResult1 = service.compareVarianteProducto(entity1, entity2);
        const compareResult2 = service.compareVarianteProducto(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
