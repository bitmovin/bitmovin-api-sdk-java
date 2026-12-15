package com.bitmovin.api.sdk.encoding.encodings.watermarking;

import com.bitmovin.api.sdk.common.BitmovinApiBuilder;
import com.bitmovin.api.sdk.common.BitmovinApiClientFactory;
import com.bitmovin.api.sdk.encoding.encodings.watermarking.nielsen.NielsenApi;

public class WatermarkingApi {
    public final NielsenApi nielsen;

    public WatermarkingApi(BitmovinApiClientFactory clientFactory) {
        if (clientFactory == null)
        {
            throw new IllegalArgumentException("Parameter 'clientFactory' may not be null.");
        }

        this.nielsen = new NielsenApi(clientFactory);
    }

    /**
     * Fluent builder for creating an instance of WatermarkingApi
     */
    public static BitmovinApiBuilder<WatermarkingApi> builder() {
        return new BitmovinApiBuilder<>(WatermarkingApi.class);
    }

}
