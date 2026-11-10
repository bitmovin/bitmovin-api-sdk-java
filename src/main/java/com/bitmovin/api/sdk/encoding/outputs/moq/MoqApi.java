package com.bitmovin.api.sdk.encoding.outputs.moq;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

import feign.Param;
import feign.QueryMap;
import feign.RequestLine;
import feign.Body;
import feign.Headers;

import com.bitmovin.api.sdk.model.*;
import com.bitmovin.api.sdk.common.BitmovinException;
import static com.bitmovin.api.sdk.common.BitmovinExceptionFactory.buildBitmovinException;
import com.bitmovin.api.sdk.common.BitmovinDateExpander;
import com.bitmovin.api.sdk.common.QueryMapWrapper;
import com.bitmovin.api.sdk.common.BitmovinApiBuilder;
import com.bitmovin.api.sdk.common.BitmovinApiClientFactory;
import com.bitmovin.api.sdk.encoding.outputs.moq.customdata.CustomdataApi;

public class MoqApi {
    public final CustomdataApi customdata;

    private final MoqApiClient apiClient;

    public MoqApi(BitmovinApiClientFactory clientFactory) {
        if (clientFactory == null)
        {
            throw new IllegalArgumentException("Parameter 'clientFactory' may not be null.");
        }

        this.apiClient = clientFactory.createApiClient(MoqApiClient.class);

        this.customdata = new CustomdataApi(clientFactory);
    }

    /**
     * Fluent builder for creating an instance of MoqApi
     */
    public static BitmovinApiBuilder<MoqApi> builder() {
        return new BitmovinApiBuilder<>(MoqApi.class);
    }
    /**
     * Create MoQ Output
     * 
     * @param moqOutput The MoQ output to be created (required)
     * @return MoqOutput
     * @throws BitmovinException if fails to make API call
     */
    public MoqOutput create(MoqOutput moqOutput) throws BitmovinException {
        try {
            return this.apiClient.create(moqOutput).getData().getResult();
        } catch (Exception ex) {
            throw buildBitmovinException(ex);
        }
    }
    /**
     * Delete MoQ Output
     * 
     * @param outputId Id of the output (required)
     * @return BitmovinResponse
     * @throws BitmovinException if fails to make API call
     */
    public BitmovinResponse delete(String outputId) throws BitmovinException {
        try {
            return this.apiClient.delete(outputId).getData().getResult();
        } catch (Exception ex) {
            throw buildBitmovinException(ex);
        }
    }
    /**
     * Get MoQ Output details
     * 
     * @param outputId Id of the output (required)
     * @return MoqOutput
     * @throws BitmovinException if fails to make API call
     */
    public MoqOutput get(String outputId) throws BitmovinException {
        try {
            return this.apiClient.get(outputId).getData().getResult();
        } catch (Exception ex) {
            throw buildBitmovinException(ex);
        }
    }
    /**
     * List MoQ Outputs
     * 
     * @return List&lt;MoqOutput&gt;
     * @throws BitmovinException if fails to make API call
     */
    public PaginationResponse<MoqOutput> list() throws BitmovinException {
        try {
            return this.apiClient.list(new QueryMapWrapper()).getData().getResult();
        } catch (Exception ex) {
            throw buildBitmovinException(ex);
        }
    }

    /**
     * List MoQ Outputs
     * 
     * @param queryParams The query parameters for sorting, filtering and paging options (optional)
     * @return List&lt;MoqOutput&gt;
     * @throws BitmovinException if fails to make API call
     */
    public PaginationResponse<MoqOutput> list(MoqOutputListQueryParams queryParams) throws BitmovinException {
        try {
            return this.apiClient.list(new QueryMapWrapper(queryParams)).getData().getResult();
        } catch (Exception ex) {
            throw buildBitmovinException(ex);
        }
    }

    interface MoqApiClient { 
        @RequestLine("POST /encoding/outputs/moq")
        ResponseEnvelope<MoqOutput> create(MoqOutput moqOutput) throws BitmovinException;
   
        @RequestLine("DELETE /encoding/outputs/moq/{output_id}")
        ResponseEnvelope<BitmovinResponse> delete(@Param(value = "output_id") String outputId) throws BitmovinException;
   
        @RequestLine("GET /encoding/outputs/moq/{output_id}")
        ResponseEnvelope<MoqOutput> get(@Param(value = "output_id") String outputId) throws BitmovinException;
   
        @RequestLine("GET /encoding/outputs/moq")
        ResponseEnvelope<PaginationResponse<MoqOutput>> list(@QueryMap QueryMapWrapper queryParams) throws BitmovinException;
    }
}
