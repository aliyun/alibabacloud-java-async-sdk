// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.bdrc20230808.models;

import com.aliyun.core.utils.ParseUtil;
import darabonba.core.sse.SSEResponseIterator;
import darabonba.core.TeaModel;
import darabonba.core.utils.CommonUtil;

import java.util.*;

public class StreamAgentEventsResponseBodyIterator extends SSEResponseIterator<StreamAgentEventsResponseBody> {

    StreamAgentEventsResponseBodyIterator() {
    }

    public static StreamAgentEventsResponseBodyIterator create() {
        return new StreamAgentEventsResponseBodyIterator();
    }

    @Override
    protected StreamAgentEventsResponseBody toModel(String data) {
        StreamAgentEventsResponseBody result = StreamAgentEventsResponseBody.create();
        Map<String, Object> object = CommonUtil.assertAsMap(ParseUtil.parseJSON(data));
        TeaModel.toModel(object, result);
        return result;
    }

}
