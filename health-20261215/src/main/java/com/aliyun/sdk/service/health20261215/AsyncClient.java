// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.health20261215;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.health20261215.models.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;

import java.util.concurrent.CompletableFuture;

public interface AsyncClient extends SdkAutoCloseable {

    static DefaultAsyncClientBuilder builder() {
        return new DefaultAsyncClientBuilder();
    }

    static AsyncClient create() {
        return builder().build();
    }

    /**
     * @param request the request parameters of GetIncident  GetIncidentRequest
     * @return GetIncidentResponse
     */
    CompletableFuture<GetIncidentResponse> getIncident(GetIncidentRequest request);

    /**
     * @param request the request parameters of GetIncidentApiGrayStatus  GetIncidentApiGrayStatusRequest
     * @return GetIncidentApiGrayStatusResponse
     */
    CompletableFuture<GetIncidentApiGrayStatusResponse> getIncidentApiGrayStatus(GetIncidentApiGrayStatusRequest request);

    /**
     * @param request the request parameters of ListIncidentImpactProducts  ListIncidentImpactProductsRequest
     * @return ListIncidentImpactProductsResponse
     */
    CompletableFuture<ListIncidentImpactProductsResponse> listIncidentImpactProducts(ListIncidentImpactProductsRequest request);

    /**
     * @param request the request parameters of ListIncidentImpactRegions  ListIncidentImpactRegionsRequest
     * @return ListIncidentImpactRegionsResponse
     */
    CompletableFuture<ListIncidentImpactRegionsResponse> listIncidentImpactRegions(ListIncidentImpactRegionsRequest request);

    /**
     * @param request the request parameters of ListIncidentImpactResources  ListIncidentImpactResourcesRequest
     * @return ListIncidentImpactResourcesResponse
     */
    CompletableFuture<ListIncidentImpactResourcesResponse> listIncidentImpactResources(ListIncidentImpactResourcesRequest request);

    /**
     * @param request the request parameters of ListIncidentProgress  ListIncidentProgressRequest
     * @return ListIncidentProgressResponse
     */
    CompletableFuture<ListIncidentProgressResponse> listIncidentProgress(ListIncidentProgressRequest request);

    /**
     * @param request the request parameters of ListIncidents  ListIncidentsRequest
     * @return ListIncidentsResponse
     */
    CompletableFuture<ListIncidentsResponse> listIncidents(ListIncidentsRequest request);

    /**
     * @param request the request parameters of ListServiceIncidents  ListServiceIncidentsRequest
     * @return ListServiceIncidentsResponse
     */
    CompletableFuture<ListServiceIncidentsResponse> listServiceIncidents(ListServiceIncidentsRequest request);

    /**
     * @param request the request parameters of ListSupportedProducts  ListSupportedProductsRequest
     * @return ListSupportedProductsResponse
     */
    CompletableFuture<ListSupportedProductsResponse> listSupportedProducts(ListSupportedProductsRequest request);

    /**
     * @param request the request parameters of ListSupportedRegions  ListSupportedRegionsRequest
     * @return ListSupportedRegionsResponse
     */
    CompletableFuture<ListSupportedRegionsResponse> listSupportedRegions(ListSupportedRegionsRequest request);

}
