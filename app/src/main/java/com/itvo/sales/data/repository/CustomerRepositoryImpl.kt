package com.itvo.sales.data.repository
import android.util.Log
import com.itvo.sales.data.local.datasource.CustomerLocalDataSource
import com.itvo.sales.data.mapper.toDomain
import com.itvo.sales.data.mapper.toEntity
import com.itvo.sales.data.remote.datasource.CustomerRemoteDataSource
import com.itvo.sales.data.remote.mapper.CustomerRemoteMapper.toDomain
import com.itvo.sales.data.remote.mapper.CustomerRemoteMapper.toDto
import com.itvo.sales.data.remote.mapper.CustomerRemoteMapper.toEntity
import com.itvo.sales.domain.model.Customer
import com.itvo.sales.domain.repository.CustomerRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
class CustomerRepositoryImpl @Inject constructor(
    private val remote: CustomerRemoteDataSource,
    private val local: CustomerLocalDataSource
) : CustomerRepository {
    override fun getCustomers(): Flow<List<Customer>> = flow {

        try {
            val response = remote.getCustomers()
            if (response.success) {
                val customers = response.data.map { it.toDomain() }
                Log.d("CUSTOMERS_OK", "Llegaron los datos: ${customers.size} clientes")
                local.replaceAll(customers.map { it.toEntity() })
            } else {
                Log.e("CUSTOMERS_API", "La API respondió, pero con success = false")
            }
        } catch (e: Exception) {
            Log.e("CUSTOMERS_ERROR", "Error de red o de conversión: ${e.message}", e)
        }
        emitAll(
            local.getCustomers()
                .map { list -> list.map { it.toDomain() } }
        )
    }
    override suspend fun findCustomerById(customerId: String): Customer? {
        val localCustomer = local.findCustomerById(customerId)
        if (localCustomer != null) {
            return localCustomer.toDomain()
        }
        return try {
            val remoteCustomer = remote.findCustomerById(customerId)
            local.saveCustomer(remoteCustomer.toEntity())
            remoteCustomer.toDomain()
        } catch (e: Exception) {
            null
        }
    }
    override suspend fun saveCustomer(customer: Customer) {
        try {
            remote.saveCustomer(customer.toDto())
            local.saveCustomer(customer.toEntity())
        } catch (e: Exception) {
            local.saveCustomer(customer.toEntity())
        }
    }
    override suspend fun deleteCustomer(customerId: String) {
        local.deleteCustomer(customerId)
    }
}