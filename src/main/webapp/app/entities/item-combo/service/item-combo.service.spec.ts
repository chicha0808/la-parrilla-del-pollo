import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IItemCombo } from '../item-combo.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../item-combo.test-samples';

import { ItemComboService } from './item-combo.service';

const requireRestSample: IItemCombo = {
  ...sampleWithRequiredData,
};

describe('ItemCombo Service', () => {
  let service: ItemComboService;
  let httpMock: HttpTestingController;
  let expectedResult: IItemCombo | IItemCombo[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(ItemComboService);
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

    it('should create a ItemCombo', () => {
      const itemCombo = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(itemCombo).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a ItemCombo', () => {
      const itemCombo = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(itemCombo).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a ItemCombo', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of ItemCombo', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a ItemCombo', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addItemComboToCollectionIfMissing', () => {
      it('should add a ItemCombo to an empty array', () => {
        const itemCombo: IItemCombo = sampleWithRequiredData;
        expectedResult = service.addItemComboToCollectionIfMissing([], itemCombo);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(itemCombo);
      });

      it('should not add a ItemCombo to an array that contains it', () => {
        const itemCombo: IItemCombo = sampleWithRequiredData;
        const itemComboCollection: IItemCombo[] = [
          {
            ...itemCombo,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addItemComboToCollectionIfMissing(itemComboCollection, itemCombo);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a ItemCombo to an array that doesn't contain it", () => {
        const itemCombo: IItemCombo = sampleWithRequiredData;
        const itemComboCollection: IItemCombo[] = [sampleWithPartialData];
        expectedResult = service.addItemComboToCollectionIfMissing(itemComboCollection, itemCombo);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(itemCombo);
      });

      it('should add only unique ItemCombo to an array', () => {
        const itemComboArray: IItemCombo[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const itemComboCollection: IItemCombo[] = [sampleWithRequiredData];
        expectedResult = service.addItemComboToCollectionIfMissing(itemComboCollection, ...itemComboArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const itemCombo: IItemCombo = sampleWithRequiredData;
        const itemCombo2: IItemCombo = sampleWithPartialData;
        expectedResult = service.addItemComboToCollectionIfMissing([], itemCombo, itemCombo2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(itemCombo);
        expect(expectedResult).toContain(itemCombo2);
      });

      it('should accept null and undefined values', () => {
        const itemCombo: IItemCombo = sampleWithRequiredData;
        expectedResult = service.addItemComboToCollectionIfMissing([], null, itemCombo, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(itemCombo);
      });

      it('should return initial array if no ItemCombo is added', () => {
        const itemComboCollection: IItemCombo[] = [sampleWithRequiredData];
        expectedResult = service.addItemComboToCollectionIfMissing(itemComboCollection, undefined, null);
        expect(expectedResult).toEqual(itemComboCollection);
      });
    });

    describe('compareItemCombo', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareItemCombo(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 24071 };
        const entity2 = null;

        const compareResult1 = service.compareItemCombo(entity1, entity2);
        const compareResult2 = service.compareItemCombo(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 24071 };
        const entity2 = { id: 5039 };

        const compareResult1 = service.compareItemCombo(entity1, entity2);
        const compareResult2 = service.compareItemCombo(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 24071 };
        const entity2 = { id: 24071 };

        const compareResult1 = service.compareItemCombo(entity1, entity2);
        const compareResult2 = service.compareItemCombo(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
