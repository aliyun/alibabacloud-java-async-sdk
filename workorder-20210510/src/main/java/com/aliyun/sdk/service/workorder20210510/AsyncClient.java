// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.workorder20210510;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.workorder20210510.models.*;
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
     * @param request the request parameters of CloseTicket  CloseTicketRequest
     * @return CloseTicketResponse
     */
    CompletableFuture<CloseTicketResponse> closeTicket(CloseTicketRequest request);

    /**
     * @param request the request parameters of CreateTicket  CreateTicketRequest
     * @return CreateTicketResponse
     */
    CompletableFuture<CreateTicketResponse> createTicket(CreateTicketRequest request);

    /**
     * @param request the request parameters of GetMessageTag  GetMessageTagRequest
     * @return GetMessageTagResponse
     */
    CompletableFuture<GetMessageTagResponse> getMessageTag(GetMessageTagRequest request);

    /**
     * @param request the request parameters of ListCategories  ListCategoriesRequest
     * @return ListCategoriesResponse
     */
    CompletableFuture<ListCategoriesResponse> listCategories(ListCategoriesRequest request);

    /**
     * @param request the request parameters of ListProducts  ListProductsRequest
     * @return ListProductsResponse
     */
    CompletableFuture<ListProductsResponse> listProducts(ListProductsRequest request);

    /**
     * @param request the request parameters of ListTicketNotes  ListTicketNotesRequest
     * @return ListTicketNotesResponse
     */
    CompletableFuture<ListTicketNotesResponse> listTicketNotes(ListTicketNotesRequest request);

    /**
     * @param request the request parameters of ListTickets  ListTicketsRequest
     * @return ListTicketsResponse
     */
    CompletableFuture<ListTicketsResponse> listTickets(ListTicketsRequest request);

    /**
     * @param request the request parameters of ReplyTicket  ReplyTicketRequest
     * @return ReplyTicketResponse
     */
    CompletableFuture<ReplyTicketResponse> replyTicket(ReplyTicketRequest request);

}
