// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link ListAiBomRequest} extends {@link RequestModel}
 *
 * <p>ListAiBomRequest</p>
 */
public class ListAiBomRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BomName")
    private String bomName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BomType")
    private Long bomType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RiskStatus")
    private String riskStatus;

    private ListAiBomRequest(Builder builder) {
        super(builder);
        this.bomName = builder.bomName;
        this.bomType = builder.bomType;
        this.currentPage = builder.currentPage;
        this.lang = builder.lang;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.pageSize = builder.pageSize;
        this.riskStatus = builder.riskStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAiBomRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bomName
     */
    public String getBomName() {
        return this.bomName;
    }

    /**
     * @return bomType
     */
    public Long getBomType() {
        return this.bomType;
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return riskStatus
     */
    public String getRiskStatus() {
        return this.riskStatus;
    }

    public static final class Builder extends Request.Builder<ListAiBomRequest, Builder> {
        private String bomName; 
        private Long bomType; 
        private Integer currentPage; 
        private String lang; 
        private Integer maxResults; 
        private String nextToken; 
        private Integer pageSize; 
        private String riskStatus; 

        private Builder() {
            super();
        } 

        private Builder(ListAiBomRequest request) {
            super(request);
            this.bomName = request.bomName;
            this.bomType = request.bomType;
            this.currentPage = request.currentPage;
            this.lang = request.lang;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.pageSize = request.pageSize;
            this.riskStatus = request.riskStatus;
        } 

        /**
         * <p>The name of the BOM asset, which is the asset subtype identifier. Fuzzy match is supported. The translated name is also reverse-looked up as an identifier for matching based on the Lang parameter. Sample values: ecsInstance, serverless, linJun, ecsImage, ecsSnapshot, containerImage, pai, modelArts, tiOne, sageMaker, azureAiService, and azureMachineLearning. For AI services and tools, specify the specific service or tool name.</p>
         * 
         * <strong>example:</strong>
         * <p>ecsInstance</p>
         */
        public Builder bomName(String bomName) {
            this.putQueryParameter("BomName", bomName);
            this.bomName = bomName;
            return this;
        }

        /**
         * <p>The BOM type. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: AI workload.</li>
         * <li><strong>1</strong>: AI image artifact.</li>
         * <li><strong>2</strong>: AI development and training.</li>
         * <li><strong>3</strong>: AI service.</li>
         * <li><strong>4</strong>: AI tool and component.
         * If you do not specify this parameter, all types are queried.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder bomType(Long bomType) {
            this.putQueryParameter("BomType", bomType);
            this.bomType = bomType;
            return this;
        }

        /**
         * <p>The page number of the current page. Default value: 1. This parameter takes effect only when the value is greater than 0.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.putQueryParameter("CurrentPage", currentPage);
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>Specifies the language type for requests and response messages. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese.</li>
         * <li><strong>en</strong>: English.</li>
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
         * <p>The maximum number of entries per page for token-based pagination. This is a reserved parameter and does not take effect in the current version. Use CurrentPage and PageSize for pagination.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token for token-based pagination. This is a reserved parameter and does not take effect in the current version. Use CurrentPage and PageSize for pagination.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-next-token</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The number of entries to return on each page. Default value: 20. This parameter takes effect only when the value is greater than 0 and does not exceed 100. Otherwise, the default value 20 is used.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>Specifies whether to filter records by risk status. Valid values:</p>
         * <ul>
         * <li><strong>YES</strong>: Returns only records with risks.</li>
         * <li><strong>NO</strong>: Returns only records without risks.
         * If you do not specify this parameter, no filtering is performed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>YES</p>
         */
        public Builder riskStatus(String riskStatus) {
            this.putQueryParameter("RiskStatus", riskStatus);
            this.riskStatus = riskStatus;
            return this;
        }

        @Override
        public ListAiBomRequest build() {
            return new ListAiBomRequest(this);
        } 

    } 

}
