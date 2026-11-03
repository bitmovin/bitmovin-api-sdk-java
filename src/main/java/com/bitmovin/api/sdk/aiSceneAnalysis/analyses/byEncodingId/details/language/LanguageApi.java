package com.bitmovin.api.sdk.aiSceneAnalysis.analyses.byEncodingId.details.language;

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

public class LanguageApi {

    private final LanguageApiClient apiClient;

    public LanguageApi(BitmovinApiClientFactory clientFactory) {
        if (clientFactory == null)
        {
            throw new IllegalArgumentException("Parameter 'clientFactory' may not be null.");
        }

        this.apiClient = clientFactory.createApiClient(LanguageApiClient.class);

    }

    /**
     * Fluent builder for creating an instance of LanguageApi
     */
    public static BitmovinApiBuilder<LanguageApi> builder() {
        return new BitmovinApiBuilder<>(LanguageApi.class);
    }
    /**
     * Get AI Scene Analysis details in a specific language
     * Returns the stored VOD analysis details in the requested language. Use Get AI Scene Analysis languages to discover available language codes. Requesting a translation does not guarantee that a result is available in that language. 
     * @param encodingId The encoding ID (required)
     * @param languageCode Language code of an available result returned by Get AI Scene Analysis languages (required)
     * @return SceneAnalysisDetailsResponse
     * @throws BitmovinException if fails to make API call
     */
    public SceneAnalysisDetailsResponse get(String encodingId, String languageCode) throws BitmovinException {
        try {
            return this.apiClient.get(encodingId, languageCode).getData().getResult();
        } catch (Exception ex) {
            throw buildBitmovinException(ex);
        }
    }

    interface LanguageApiClient { 
        @RequestLine("GET /ai-scene-analysis/analyses/by-encoding-id/{encoding_id}/details/language/{language_code}")
        ResponseEnvelope<SceneAnalysisDetailsResponse> get(@Param(value = "encoding_id") String encodingId, @Param(value = "language_code") String languageCode) throws BitmovinException;
    }
}
