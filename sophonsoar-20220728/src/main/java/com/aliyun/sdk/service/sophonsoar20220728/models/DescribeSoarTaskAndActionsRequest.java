// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sophonsoar20220728.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link DescribeSoarTaskAndActionsRequest} extends {@link RequestModel}
 *
 * <p>DescribeSoarTaskAndActionsRequest</p>
 */
public class DescribeSoarTaskAndActionsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("QueryType")
    private String queryType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("QueryValue")
    private String queryValue;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RequestUuid")
    private String requestUuid;

    private DescribeSoarTaskAndActionsRequest(Builder builder) {
        super(builder);
        this.lang = builder.lang;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.queryType = builder.queryType;
        this.queryValue = builder.queryValue;
        this.requestUuid = builder.requestUuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSoarTaskAndActionsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return queryType
     */
    public String getQueryType() {
        return this.queryType;
    }

    /**
     * @return queryValue
     */
    public String getQueryValue() {
        return this.queryValue;
    }

    /**
     * @return requestUuid
     */
    public String getRequestUuid() {
        return this.requestUuid;
    }

    public static final class Builder extends Request.Builder<DescribeSoarTaskAndActionsRequest, Builder> {
        private String lang; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String queryType; 
        private String queryValue; 
        private String requestUuid; 

        private Builder() {
            super();
        } 

        private Builder(DescribeSoarTaskAndActionsRequest request) {
            super(request);
            this.lang = request.lang;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.queryType = request.queryType;
            this.queryValue = request.queryValue;
            this.requestUuid = request.requestUuid;
        } 

        /**
         * <p>The language of the request and response. Valid values:</p>
         * <ul>
         * <li><p><strong>zh</strong> (default): Chinese</p>
         * </li>
         * <li><p><strong>en</strong>: English</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The page number. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries to return on each page. The maximum value is 20. If you do not specify this parameter, 10 entries are returned.</p>
         * <blockquote>
         * <p>Specify a value for this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The trigger type of the task. Valid values:</p>
         * <ul>
         * <li><p><strong>stream</strong>: The task is triggered by a data stream.</p>
         * </li>
         * <li><p><strong>debug</strong>: The task is triggered by a debugging process.</p>
         * </li>
         * <li><p><strong>manual</strong>: The task is triggered manually.</p>
         * </li>
         * <li><p><strong>timer</strong>: The task is triggered by a timer.</p>
         * </li>
         * <li><p><strong>SubInvoke</strong>: The task is triggered by a child flow.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>debug</p>
         */
        public Builder queryType(String queryType) {
            this.putQueryParameter("QueryType", queryType);
            this.queryType = queryType;
            return this;
        }

        /**
         * <p>The input parameter of the playbook.</p>
         * 
         * <strong>example:</strong>
         * <p>input</p>
         */
        public Builder queryValue(String queryValue) {
            this.putQueryParameter("QueryValue", queryValue);
            this.queryValue = queryValue;
            return this;
        }

        /**
         * <p>The UUID of the playbook task.</p>
         * 
         * <strong>example:</strong>
         * <p>1077f2f9-25e8-42d9-bfdf-1528e1313f6d</p>
         */
        public Builder requestUuid(String requestUuid) {
            this.putQueryParameter("RequestUuid", requestUuid);
            this.requestUuid = requestUuid;
            return this;
        }

        @Override
        public DescribeSoarTaskAndActionsRequest build() {
            return new DescribeSoarTaskAndActionsRequest(this);
        } 

    } 

}
