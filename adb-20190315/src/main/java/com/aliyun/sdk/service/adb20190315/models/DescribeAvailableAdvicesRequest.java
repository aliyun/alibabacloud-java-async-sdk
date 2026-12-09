// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.adb20190315.models;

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
 * {@link DescribeAvailableAdvicesRequest} extends {@link RequestModel}
 *
 * <p>DescribeAvailableAdvicesRequest</p>
 */
public class DescribeAvailableAdvicesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AdviceDate")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long adviceDate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AdviceType")
    private String adviceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBClusterId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBClusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Keyword")
    private String keyword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    @com.aliyun.core.annotation.Validation(required = true)
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Order")
    private String order;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SchemaTableName")
    private String schemaTableName;

    private DescribeAvailableAdvicesRequest(Builder builder) {
        super(builder);
        this.adviceDate = builder.adviceDate;
        this.adviceType = builder.adviceType;
        this.DBClusterId = builder.DBClusterId;
        this.keyword = builder.keyword;
        this.lang = builder.lang;
        this.order = builder.order;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.regionId = builder.regionId;
        this.schemaTableName = builder.schemaTableName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAvailableAdvicesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return adviceDate
     */
    public Long getAdviceDate() {
        return this.adviceDate;
    }

    /**
     * @return adviceType
     */
    public String getAdviceType() {
        return this.adviceType;
    }

    /**
     * @return DBClusterId
     */
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    /**
     * @return keyword
     */
    public String getKeyword() {
        return this.keyword;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return order
     */
    public String getOrder() {
        return this.order;
    }

    /**
     * @return pageNumber
     */
    public Long getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Long getPageSize() {
        return this.pageSize;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return schemaTableName
     */
    public String getSchemaTableName() {
        return this.schemaTableName;
    }

    public static final class Builder extends Request.Builder<DescribeAvailableAdvicesRequest, Builder> {
        private Long adviceDate; 
        private String adviceType; 
        private String DBClusterId; 
        private String keyword; 
        private String lang; 
        private String order; 
        private Long pageNumber; 
        private Long pageSize; 
        private String regionId; 
        private String schemaTableName; 

        private Builder() {
            super();
        } 

        private Builder(DescribeAvailableAdvicesRequest request) {
            super(request);
            this.adviceDate = request.adviceDate;
            this.adviceType = request.adviceType;
            this.DBClusterId = request.DBClusterId;
            this.keyword = request.keyword;
            this.lang = request.lang;
            this.order = request.order;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.regionId = request.regionId;
            this.schemaTableName = request.schemaTableName;
        } 

        /**
         * <p>The generation date of the suggestion, in the yyyyMMdd format (UTC).</p>
         * <blockquote>
         * <p>Data is generated after analysis in the early morning every day. Therefore, you must specify a date of T-1 or earlier to query the data. For example, if the current date is 20240627, you must specify 20240626 or an earlier date.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20221124</p>
         */
        public Builder adviceDate(Long adviceDate) {
            this.putQueryParameter("AdviceDate", adviceDate);
            this.adviceDate = adviceDate;
            return this;
        }

        /**
         * <p>The type of the suggestion. Valid values:</p>
         * <ul>
         * <li><strong>INDEX</strong>: Index optimization.</li>
         * <li><strong>TIERING</strong>: Hot and cold data optimization.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Index</p>
         */
        public Builder adviceType(String adviceType) {
            this.putQueryParameter("AdviceType", adviceType);
            this.adviceType = adviceType;
            return this;
        }

        /**
         * <p>The cluster ID.</p>
         * <blockquote>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/129857.html">DescribeDBClusters</a> operation to query the cluster ID of a Data Warehouse Edition cluster.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>am-bp198m028ih55****</p>
         */
        public Builder DBClusterId(String DBClusterId) {
            this.putQueryParameter("DBClusterId", DBClusterId);
            this.DBClusterId = DBClusterId;
            return this;
        }

        /**
         * <p>The query keyword. Fuzzy search by table name is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>you_table_name</p>
         */
        public Builder keyword(String keyword) {
            this.putQueryParameter("Keyword", keyword);
            this.keyword = keyword;
            return this;
        }

        /**
         * <p>The display language of the suggestions. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Simplified Chinese (default).</li>
         * <li><strong>en</strong>: English.</li>
         * <li><strong>ja</strong>: Japanese.</li>
         * <li><strong>zh-tw</strong>: Traditional Chinese.</li>
         * </ul>
         * <p>This parameter is required.</p>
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
         * <p>The field by which to sort the query results. The value is a JSON string, such as <code>[{&quot;Field&quot;:&quot;SchemaName&quot;,&quot;Type&quot;:&quot;Asc&quot;}]</code>.</p>
         * <ul>
         * <li><code>Field</code>: the sort field. Valid values:<ul>
         * <li><code>SchemaName</code>: the database name.</li>
         * <li><code>TableName</code>: the table name.</li>
         * <li><code>Benefit</code>: the expected optimization benefit.</li>
         * </ul>
         * </li>
         * <li><code>Type</code>: the sort order. Valid values:<ul>
         * <li><code>Asc</code>: ascending order.</li>
         * <li><code>Desc</code>: descending order.</li>
         * </ul>
         * </li>
         * </ul>
         * <blockquote>
         * <p>If this parameter is not specified, the results are sorted in descending order of the expected optimization benefit by default.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Field&quot;:&quot;Benefit&quot;,&quot;Type&quot;:&quot;Desc&quot;}]</p>
         */
        public Builder order(String order) {
            this.putQueryParameter("Order", order);
            this.order = order;
            return this;
        }

        /**
         * <p>The page number. The value must be greater than 0 and less than or equal to the maximum value of the Integer data type. Default value: 1.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Long pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page. Valid values:</p>
         * <ul>
         * <li><strong>30</strong> (default)</li>
         * <li><strong>50</strong></li>
         * <li><strong>100</strong></li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder pageSize(Long pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <blockquote>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/143074.html">DescribeRegions</a> operation to query the IDs of available regions.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The concatenated string of the database name and table name.</p>
         * 
         * <strong>example:</strong>
         * <p>tpch.lineitem</p>
         */
        public Builder schemaTableName(String schemaTableName) {
            this.putQueryParameter("SchemaTableName", schemaTableName);
            this.schemaTableName = schemaTableName;
            return this;
        }

        @Override
        public DescribeAvailableAdvicesRequest build() {
            return new DescribeAvailableAdvicesRequest(this);
        } 

    } 

}
