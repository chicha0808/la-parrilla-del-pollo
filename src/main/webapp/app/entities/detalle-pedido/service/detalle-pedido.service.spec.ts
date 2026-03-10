import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IDetallePedido } from '../detalle-pedido.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../detalle-pedido.test-samples';

import { DetallePedidoService } from './detalle-pedido.service';

const requireRestSample: IDetallePedido = {
  ...sampleWithRequiredData,
};

describe('DetallePedido Service', () => {
  let service: DetallePedidoService;
  let httpMock: HttpTestingController;
  let expectedResult: IDetallePedido | IDetallePedido[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(DetallePedidoService);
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

    it('should create a DetallePedido', () => {
      const detallePedido = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(detallePedido).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a DetallePedido', () => {
      const detallePedido = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(detallePedido).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a DetallePedido', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of DetallePedido', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a DetallePedido', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addDetallePedidoToCollectionIfMissing', () => {
      it('should add a DetallePedido to an empty array', () => {
        const detallePedido: IDetallePedido = sampleWithRequiredData;
        expectedResult = service.addDetallePedidoToCollectionIfMissing([], detallePedido);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(detallePedido);
      });

      it('should not add a DetallePedido to an array that contains it', () => {
        const detallePedido: IDetallePedido = sampleWithRequiredData;
        const detallePedidoCollection: IDetallePedido[] = [
          {
            ...detallePedido,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addDetallePedidoToCollectionIfMissing(detallePedidoCollection, detallePedido);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a DetallePedido to an array that doesn't contain it", () => {
        const detallePedido: IDetallePedido = sampleWithRequiredData;
        const detallePedidoCollection: IDetallePedido[] = [sampleWithPartialData];
        expectedResult = service.addDetallePedidoToCollectionIfMissing(detallePedidoCollection, detallePedido);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(detallePedido);
      });

      it('should add only unique DetallePedido to an array', () => {
        const detallePedidoArray: IDetallePedido[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const detallePedidoCollection: IDetallePedido[] = [sampleWithRequiredData];
        expectedResult = service.addDetallePedidoToCollectionIfMissing(detallePedidoCollection, ...detallePedidoArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const detallePedido: IDetallePedido = sampleWithRequiredData;
        const detallePedido2: IDetallePedido = sampleWithPartialData;
        expectedResult = service.addDetallePedidoToCollectionIfMissing([], detallePedido, detallePedido2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(detallePedido);
        expect(expectedResult).toContain(detallePedido2);
      });

      it('should accept null and undefined values', () => {
        const detallePedido: IDetallePedido = sampleWithRequiredData;
        expectedResult = service.addDetallePedidoToCollectionIfMissing([], null, detallePedido, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(detallePedido);
      });

      it('should return initial array if no DetallePedido is added', () => {
        const detallePedidoCollection: IDetallePedido[] = [sampleWithRequiredData];
        expectedResult = service.addDetallePedidoToCollectionIfMissing(detallePedidoCollection, undefined, null);
        expect(expectedResult).toEqual(detallePedidoCollection);
      });
    });

    describe('compareDetallePedido', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareDetallePedido(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 9096 };
        const entity2 = null;

        const compareResult1 = service.compareDetallePedido(entity1, entity2);
        const compareResult2 = service.compareDetallePedido(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 9096 };
        const entity2 = { id: 13696 };

        const compareResult1 = service.compareDetallePedido(entity1, entity2);
        const compareResult2 = service.compareDetallePedido(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 9096 };
        const entity2 = { id: 9096 };

        const compareResult1 = service.compareDetallePedido(entity1, entity2);
        const compareResult2 = service.compareDetallePedido(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
