import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { ITurnoCaja } from '../turno-caja.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../turno-caja.test-samples';

import { RestTurnoCaja, TurnoCajaService } from './turno-caja.service';

const requireRestSample: RestTurnoCaja = {
  ...sampleWithRequiredData,
  fechaApertura: sampleWithRequiredData.fechaApertura?.toJSON(),
  fechaCierre: sampleWithRequiredData.fechaCierre?.toJSON(),
  fechaCreacion: sampleWithRequiredData.fechaCreacion?.toJSON(),
  fechaActualizacion: sampleWithRequiredData.fechaActualizacion?.toJSON(),
};

describe('TurnoCaja Service', () => {
  let service: TurnoCajaService;
  let httpMock: HttpTestingController;
  let expectedResult: ITurnoCaja | ITurnoCaja[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(TurnoCajaService);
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

    it('should create a TurnoCaja', () => {
      const turnoCaja = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(turnoCaja).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a TurnoCaja', () => {
      const turnoCaja = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(turnoCaja).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a TurnoCaja', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of TurnoCaja', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a TurnoCaja', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addTurnoCajaToCollectionIfMissing', () => {
      it('should add a TurnoCaja to an empty array', () => {
        const turnoCaja: ITurnoCaja = sampleWithRequiredData;
        expectedResult = service.addTurnoCajaToCollectionIfMissing([], turnoCaja);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(turnoCaja);
      });

      it('should not add a TurnoCaja to an array that contains it', () => {
        const turnoCaja: ITurnoCaja = sampleWithRequiredData;
        const turnoCajaCollection: ITurnoCaja[] = [
          {
            ...turnoCaja,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addTurnoCajaToCollectionIfMissing(turnoCajaCollection, turnoCaja);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a TurnoCaja to an array that doesn't contain it", () => {
        const turnoCaja: ITurnoCaja = sampleWithRequiredData;
        const turnoCajaCollection: ITurnoCaja[] = [sampleWithPartialData];
        expectedResult = service.addTurnoCajaToCollectionIfMissing(turnoCajaCollection, turnoCaja);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(turnoCaja);
      });

      it('should add only unique TurnoCaja to an array', () => {
        const turnoCajaArray: ITurnoCaja[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const turnoCajaCollection: ITurnoCaja[] = [sampleWithRequiredData];
        expectedResult = service.addTurnoCajaToCollectionIfMissing(turnoCajaCollection, ...turnoCajaArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const turnoCaja: ITurnoCaja = sampleWithRequiredData;
        const turnoCaja2: ITurnoCaja = sampleWithPartialData;
        expectedResult = service.addTurnoCajaToCollectionIfMissing([], turnoCaja, turnoCaja2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(turnoCaja);
        expect(expectedResult).toContain(turnoCaja2);
      });

      it('should accept null and undefined values', () => {
        const turnoCaja: ITurnoCaja = sampleWithRequiredData;
        expectedResult = service.addTurnoCajaToCollectionIfMissing([], null, turnoCaja, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(turnoCaja);
      });

      it('should return initial array if no TurnoCaja is added', () => {
        const turnoCajaCollection: ITurnoCaja[] = [sampleWithRequiredData];
        expectedResult = service.addTurnoCajaToCollectionIfMissing(turnoCajaCollection, undefined, null);
        expect(expectedResult).toEqual(turnoCajaCollection);
      });
    });

    describe('compareTurnoCaja', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareTurnoCaja(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 22448 };
        const entity2 = null;

        const compareResult1 = service.compareTurnoCaja(entity1, entity2);
        const compareResult2 = service.compareTurnoCaja(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 22448 };
        const entity2 = { id: 531 };

        const compareResult1 = service.compareTurnoCaja(entity1, entity2);
        const compareResult2 = service.compareTurnoCaja(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 22448 };
        const entity2 = { id: 22448 };

        const compareResult1 = service.compareTurnoCaja(entity1, entity2);
        const compareResult2 = service.compareTurnoCaja(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
