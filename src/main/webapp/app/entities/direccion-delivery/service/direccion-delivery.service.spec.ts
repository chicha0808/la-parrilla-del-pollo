import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IDireccionDelivery } from '../direccion-delivery.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../direccion-delivery.test-samples';

import { DireccionDeliveryService } from './direccion-delivery.service';

const requireRestSample: IDireccionDelivery = {
  ...sampleWithRequiredData,
};

describe('DireccionDelivery Service', () => {
  let service: DireccionDeliveryService;
  let httpMock: HttpTestingController;
  let expectedResult: IDireccionDelivery | IDireccionDelivery[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(DireccionDeliveryService);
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

    it('should create a DireccionDelivery', () => {
      const direccionDelivery = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(direccionDelivery).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a DireccionDelivery', () => {
      const direccionDelivery = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(direccionDelivery).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a DireccionDelivery', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of DireccionDelivery', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a DireccionDelivery', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addDireccionDeliveryToCollectionIfMissing', () => {
      it('should add a DireccionDelivery to an empty array', () => {
        const direccionDelivery: IDireccionDelivery = sampleWithRequiredData;
        expectedResult = service.addDireccionDeliveryToCollectionIfMissing([], direccionDelivery);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(direccionDelivery);
      });

      it('should not add a DireccionDelivery to an array that contains it', () => {
        const direccionDelivery: IDireccionDelivery = sampleWithRequiredData;
        const direccionDeliveryCollection: IDireccionDelivery[] = [
          {
            ...direccionDelivery,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addDireccionDeliveryToCollectionIfMissing(direccionDeliveryCollection, direccionDelivery);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a DireccionDelivery to an array that doesn't contain it", () => {
        const direccionDelivery: IDireccionDelivery = sampleWithRequiredData;
        const direccionDeliveryCollection: IDireccionDelivery[] = [sampleWithPartialData];
        expectedResult = service.addDireccionDeliveryToCollectionIfMissing(direccionDeliveryCollection, direccionDelivery);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(direccionDelivery);
      });

      it('should add only unique DireccionDelivery to an array', () => {
        const direccionDeliveryArray: IDireccionDelivery[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const direccionDeliveryCollection: IDireccionDelivery[] = [sampleWithRequiredData];
        expectedResult = service.addDireccionDeliveryToCollectionIfMissing(direccionDeliveryCollection, ...direccionDeliveryArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const direccionDelivery: IDireccionDelivery = sampleWithRequiredData;
        const direccionDelivery2: IDireccionDelivery = sampleWithPartialData;
        expectedResult = service.addDireccionDeliveryToCollectionIfMissing([], direccionDelivery, direccionDelivery2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(direccionDelivery);
        expect(expectedResult).toContain(direccionDelivery2);
      });

      it('should accept null and undefined values', () => {
        const direccionDelivery: IDireccionDelivery = sampleWithRequiredData;
        expectedResult = service.addDireccionDeliveryToCollectionIfMissing([], null, direccionDelivery, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(direccionDelivery);
      });

      it('should return initial array if no DireccionDelivery is added', () => {
        const direccionDeliveryCollection: IDireccionDelivery[] = [sampleWithRequiredData];
        expectedResult = service.addDireccionDeliveryToCollectionIfMissing(direccionDeliveryCollection, undefined, null);
        expect(expectedResult).toEqual(direccionDeliveryCollection);
      });
    });

    describe('compareDireccionDelivery', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareDireccionDelivery(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 1050 };
        const entity2 = null;

        const compareResult1 = service.compareDireccionDelivery(entity1, entity2);
        const compareResult2 = service.compareDireccionDelivery(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 1050 };
        const entity2 = { id: 26860 };

        const compareResult1 = service.compareDireccionDelivery(entity1, entity2);
        const compareResult2 = service.compareDireccionDelivery(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 1050 };
        const entity2 = { id: 1050 };

        const compareResult1 = service.compareDireccionDelivery(entity1, entity2);
        const compareResult2 = service.compareDireccionDelivery(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
