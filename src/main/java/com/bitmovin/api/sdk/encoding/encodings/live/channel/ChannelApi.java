package com.bitmovin.api.sdk.encoding.encodings.live.channel;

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

public class ChannelApi {

    private final ChannelApiClient apiClient;

    public ChannelApi(BitmovinApiClientFactory clientFactory) {
        if (clientFactory == null)
        {
            throw new IllegalArgumentException("Parameter 'clientFactory' may not be null.");
        }

        this.apiClient = clientFactory.createApiClient(ChannelApiClient.class);

    }

    /**
     * Fluent builder for creating an instance of ChannelApi
     */
    public static BitmovinApiBuilder<ChannelApi> builder() {
        return new BitmovinApiBuilder<>(ChannelApi.class);
    }
    /**
     * Get Live Channel Encoding Start Details
     * 
     * @param encodingId Id of the encoding (required)
     * @return StartLiveChannelRequest
     * @throws BitmovinException if fails to make API call
     */
    public StartLiveChannelRequest getStartRequest(String encodingId) throws BitmovinException {
        try {
            return this.apiClient.getStartRequest(encodingId).getData().getResult();
        } catch (Exception ex) {
            throw buildBitmovinException(ex);
        }
    }
    /**
     * Start Live Channel Encoding
     * Starts a live encoding as a 24/7 live channel. The number of parallel live channels per organization is limited, and running live channels also count towards the limit of started live encodings.
     * @param encodingId Id of the encoding (required)
     * @param startLiveChannelRequest Live Channel startup options (required)
     * @return BitmovinResponse
     * @throws BitmovinException if fails to make API call
     */
    public BitmovinResponse start(String encodingId, StartLiveChannelRequest startLiveChannelRequest) throws BitmovinException {
        try {
            return this.apiClient.start(encodingId, startLiveChannelRequest).getData().getResult();
        } catch (Exception ex) {
            throw buildBitmovinException(ex);
        }
    }

    interface ChannelApiClient { 
        @RequestLine("GET /encoding/encodings/{encoding_id}/live/channel/start")
        ResponseEnvelope<StartLiveChannelRequest> getStartRequest(@Param(value = "encoding_id") String encodingId) throws BitmovinException;
   
        @RequestLine("POST /encoding/encodings/{encoding_id}/live/channel/start")
        ResponseEnvelope<BitmovinResponse> start(@Param(value = "encoding_id") String encodingId, StartLiveChannelRequest startLiveChannelRequest) throws BitmovinException;
    }
}
