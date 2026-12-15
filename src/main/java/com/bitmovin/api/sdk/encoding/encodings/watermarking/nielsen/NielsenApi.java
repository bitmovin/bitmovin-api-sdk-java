package com.bitmovin.api.sdk.encoding.encodings.watermarking.nielsen;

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

public class NielsenApi {

    private final NielsenApiClient apiClient;

    public NielsenApi(BitmovinApiClientFactory clientFactory) {
        if (clientFactory == null)
        {
            throw new IllegalArgumentException("Parameter 'clientFactory' may not be null.");
        }

        this.apiClient = clientFactory.createApiClient(NielsenApiClient.class);

    }

    /**
     * Fluent builder for creating an instance of NielsenApi
     */
    public static BitmovinApiBuilder<NielsenApi> builder() {
        return new BitmovinApiBuilder<>(NielsenApi.class);
    }
    /**
     * Create or replace Nielsen Watermarking Configuration
     * 
     * @param encodingId Id of the encoding. (required)
     * @param nielsenWatermarkingConfiguration The Nielsen Watermarking Configuration to be created (required)
     * @return NielsenWatermarkingConfiguration
     * @throws BitmovinException if fails to make API call
     */
    public NielsenWatermarkingConfiguration create(String encodingId, NielsenWatermarkingConfiguration nielsenWatermarkingConfiguration) throws BitmovinException {
        try {
            return this.apiClient.create(encodingId, nielsenWatermarkingConfiguration).getData().getResult();
        } catch (Exception ex) {
            throw buildBitmovinException(ex);
        }
    }
    /**
     * Delete Nielsen Watermarking Configuration
     * 
     * @param encodingId Id of the encoding. (required)
     * @return BitmovinResponse
     * @throws BitmovinException if fails to make API call
     */
    public BitmovinResponse delete(String encodingId) throws BitmovinException {
        try {
            return this.apiClient.delete(encodingId).getData().getResult();
        } catch (Exception ex) {
            throw buildBitmovinException(ex);
        }
    }
    /**
     * Get Nielsen Watermarking Configuration
     * 
     * @param encodingId Id of the encoding. (required)
     * @return NielsenWatermarkingConfiguration
     * @throws BitmovinException if fails to make API call
     */
    public NielsenWatermarkingConfiguration get(String encodingId) throws BitmovinException {
        try {
            return this.apiClient.get(encodingId).getData().getResult();
        } catch (Exception ex) {
            throw buildBitmovinException(ex);
        }
    }

    interface NielsenApiClient { 
        @RequestLine("POST /encoding/encodings/{encoding_id}/watermarking/nielsen")
        ResponseEnvelope<NielsenWatermarkingConfiguration> create(@Param(value = "encoding_id") String encodingId, NielsenWatermarkingConfiguration nielsenWatermarkingConfiguration) throws BitmovinException;
   
        @RequestLine("DELETE /encoding/encodings/{encoding_id}/watermarking/nielsen")
        ResponseEnvelope<BitmovinResponse> delete(@Param(value = "encoding_id") String encodingId) throws BitmovinException;
   
        @RequestLine("GET /encoding/encodings/{encoding_id}/watermarking/nielsen")
        ResponseEnvelope<NielsenWatermarkingConfiguration> get(@Param(value = "encoding_id") String encodingId) throws BitmovinException;
    }
}
