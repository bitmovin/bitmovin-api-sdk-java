package com.bitmovin.api.sdk.encoding.encodings.inputStreams.hdr10Plus;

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

public class Hdr10PlusApi {

    private final Hdr10PlusApiClient apiClient;

    public Hdr10PlusApi(BitmovinApiClientFactory clientFactory) {
        if (clientFactory == null)
        {
            throw new IllegalArgumentException("Parameter 'clientFactory' may not be null.");
        }

        this.apiClient = clientFactory.createApiClient(Hdr10PlusApiClient.class);

    }

    /**
     * Fluent builder for creating an instance of Hdr10PlusApi
     */
    public static BitmovinApiBuilder<Hdr10PlusApi> builder() {
        return new BitmovinApiBuilder<>(Hdr10PlusApi.class);
    }
    /**
     * Create HDR10+ Input Stream
     * 
     * @param encodingId Id of the encoding. (required)
     * @param hdr10PlusInputStream The HDR10+ input stream to be created (required)
     * @return Hdr10PlusInputStream
     * @throws BitmovinException if fails to make API call
     */
    public Hdr10PlusInputStream create(String encodingId, Hdr10PlusInputStream hdr10PlusInputStream) throws BitmovinException {
        try {
            return this.apiClient.create(encodingId, hdr10PlusInputStream).getData().getResult();
        } catch (Exception ex) {
            throw buildBitmovinException(ex);
        }
    }
    /**
     * Delete HDR10+ Input Stream
     * 
     * @param encodingId Id of the encoding. (required)
     * @param hdr10PlusInputStreamId Id of the HDR10+ input stream. (required)
     * @return BitmovinResponse
     * @throws BitmovinException if fails to make API call
     */
    public BitmovinResponse delete(String encodingId, String hdr10PlusInputStreamId) throws BitmovinException {
        try {
            return this.apiClient.delete(encodingId, hdr10PlusInputStreamId).getData().getResult();
        } catch (Exception ex) {
            throw buildBitmovinException(ex);
        }
    }
    /**
     * Get HDR10+ Input Stream details
     * 
     * @param encodingId Id of the encoding. (required)
     * @param hdr10PlusInputStreamId Id of the HDR10+ input stream. (required)
     * @return Hdr10PlusInputStream
     * @throws BitmovinException if fails to make API call
     */
    public Hdr10PlusInputStream get(String encodingId, String hdr10PlusInputStreamId) throws BitmovinException {
        try {
            return this.apiClient.get(encodingId, hdr10PlusInputStreamId).getData().getResult();
        } catch (Exception ex) {
            throw buildBitmovinException(ex);
        }
    }
    /**
     * List HDR10+ Input Streams
     * 
     * @param encodingId Id of the encoding. (required)
     * @return List&lt;Hdr10PlusInputStream&gt;
     * @throws BitmovinException if fails to make API call
     */
    public PaginationResponse<Hdr10PlusInputStream> list(String encodingId) throws BitmovinException {
        try {
            return this.apiClient.list(encodingId, new QueryMapWrapper()).getData().getResult();
        } catch (Exception ex) {
            throw buildBitmovinException(ex);
        }
    }

    /**
     * List HDR10+ Input Streams
     * 
     * @param encodingId Id of the encoding. (required)
     * @param queryParams The query parameters for sorting, filtering and paging options (optional)
     * @return List&lt;Hdr10PlusInputStream&gt;
     * @throws BitmovinException if fails to make API call
     */
    public PaginationResponse<Hdr10PlusInputStream> list(String encodingId, Hdr10PlusInputStreamListQueryParams queryParams) throws BitmovinException {
        try {
            return this.apiClient.list(encodingId, new QueryMapWrapper(queryParams)).getData().getResult();
        } catch (Exception ex) {
            throw buildBitmovinException(ex);
        }
    }

    interface Hdr10PlusApiClient { 
        @RequestLine("POST /encoding/encodings/{encoding_id}/input-streams/hdr10-plus")
        ResponseEnvelope<Hdr10PlusInputStream> create(@Param(value = "encoding_id") String encodingId, Hdr10PlusInputStream hdr10PlusInputStream) throws BitmovinException;
   
        @RequestLine("DELETE /encoding/encodings/{encoding_id}/input-streams/hdr10-plus/{hdr10_plus_input_stream_id}")
        ResponseEnvelope<BitmovinResponse> delete(@Param(value = "encoding_id") String encodingId, @Param(value = "hdr10_plus_input_stream_id") String hdr10PlusInputStreamId) throws BitmovinException;
   
        @RequestLine("GET /encoding/encodings/{encoding_id}/input-streams/hdr10-plus/{hdr10_plus_input_stream_id}")
        ResponseEnvelope<Hdr10PlusInputStream> get(@Param(value = "encoding_id") String encodingId, @Param(value = "hdr10_plus_input_stream_id") String hdr10PlusInputStreamId) throws BitmovinException;
   
        @RequestLine("GET /encoding/encodings/{encoding_id}/input-streams/hdr10-plus")
        ResponseEnvelope<PaginationResponse<Hdr10PlusInputStream>> list(@Param(value = "encoding_id") String encodingId, @QueryMap QueryMapWrapper queryParams) throws BitmovinException;
    }
}
