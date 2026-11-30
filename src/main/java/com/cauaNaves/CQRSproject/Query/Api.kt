package com.cauaNaves.CQRSproject.Query

import com.cauaNaves.CQRSproject.Read_model.OrderSummary
import com.cauaNaves.CQRSproject.Read_model.ProductSummary
import org.springframework.data.jpa.repository.JpaRepository
import java.lang.String
import java.util.UUID

class GetOrdensQuery
class GetProductsQuery

interface OrderSummaryRepository : JpaRepository<OrderSummary, UUID>
interface ProductSummaryRepository : JpaRepository<ProductSummary, String>